package com.ycz.financialdatapaywall.controller;

import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.ycz.financialdatapaywall.model.FinancialData;
import com.ycz.financialdatapaywall.model.Role;
import com.ycz.financialdatapaywall.model.User;
import com.ycz.financialdatapaywall.repository.RoleRepository;
import com.ycz.financialdatapaywall.repository.UserRepository;
import com.ycz.financialdatapaywall.service.FinancialDataService;
import com.ycz.financialdatapaywall.service.StripeService;
import com.ycz.financialdatapaywall.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class PageController {

    private final FinancialDataService financialDataService;
    private final UserService userService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final StripeService stripeService;

    @Autowired
    public PageController(FinancialDataService financialDataService, UserService userService, UserRepository userRepository, RoleRepository roleRepository, StripeService stripeService) {
        this.financialDataService = financialDataService;
        this.userService = userService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.stripeService = stripeService;
    }

    @GetMapping("/article/{id}")
    public String viewArticle(@PathVariable Long id, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return financialDataService.getFinancialDataById(id)
                .map(article -> {
                    if ("PREMIUM".equals(article.getAccessLevel())) {
                        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
                        boolean isSubscriber = authorities.stream()
                                .anyMatch(a -> a.getAuthority().equals("ROLE_SUBSCRIBER"));

                        if (!isSubscriber) {
                            return "redirect:/premium";
                        }
                    }
                    model.addAttribute("article", article);
                    return "article-detail";
                })
                .orElse("redirect:/");
    }

    @PostMapping("/subscribe")
    public RedirectView createCheckoutSession(Authentication authentication) throws StripeException {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Session checkoutSession = stripeService.createCheckoutSession(user.getEmail());
        return new RedirectView(checkoutSession.getUrl());
    }

    @GetMapping("/payment/success")
    public String paymentSuccess(@RequestParam("session_id") String sessionId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Role subscriberRole = roleRepository.findByName("ROLE_SUBSCRIBER");
        user.getRoles().add(subscriberRole);
        userRepository.save(user);

        List<GrantedAuthority> updatedAuthorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
        Authentication newAuth = new UsernamePasswordAuthenticationToken(
                authentication.getPrincipal(),
                authentication.getCredentials(),
                updatedAuthorities
        );
        SecurityContextHolder.getContext().setAuthentication(newAuth);

        return "payment-success";
    }

    @GetMapping("/payment/cancel")
    public String paymentCancel() {
        return "payment-cancel";
    }

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @GetMapping("/")
    public String viewHomePage(Model model) {
        List<FinancialData> freeContent = financialDataService.getFreeContent();
        model.addAttribute("freeArticles", freeContent);
        return "index";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("user") User user) {
        userService.registerNewUser(user);
        return "redirect:/login";
    }

    @GetMapping("/premium")
    public String viewPremiumPage(Model model) {
        List<FinancialData> premiumContent = financialDataService.getPremiumContent();
        model.addAttribute("premiumArticles", premiumContent);
        return "premium";
    }
}