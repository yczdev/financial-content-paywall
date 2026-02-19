package com.ycz.financialdatapaywall.config;

import com.ycz.financialdatapaywall.model.FinancialData;
import com.ycz.financialdatapaywall.model.Role;
import com.ycz.financialdatapaywall.repository.FinancialDataRepository;
import com.ycz.financialdatapaywall.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private FinancialDataRepository financialDataRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.findByName("ROLE_USER") == null) {
            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }
        if (roleRepository.findByName("ROLE_SUBSCRIBER") == null) {
            Role subscriberRole = new Role();
            subscriberRole.setName("ROLE_SUBSCRIBER");
            roleRepository.save(subscriberRole);
        }

        financialDataRepository.deleteAll();

        // --- FREE ARTICLES ---
        FinancialData free1 = new FinancialData();
        free1.setTitle("Understanding Market Volatility in Late 2025");
        free1.setContent("Market volatility is a measure of the tendency of a market's prices to change over time. In late 2025, several key factors are contributing to increased volatility. These include geopolitical tensions in Eastern Europe, shifting monetary policies from central banks like the RBI and the Federal Reserve, and supply chain disruptions affecting the global tech and manufacturing sectors. Investors are advised to diversify their portfolios and consider long-term strategies rather than reacting to short-term market noise. Hedging strategies, such as using options or inverse ETFs, can also provide a buffer against sudden downturns.");
        free1.setAccessLevel("FREE");
        financialDataRepository.save(free1);

        FinancialData free2 = new FinancialData();
        free2.setTitle("The Rise of Green Bonds in India");
        free2.setContent("Green bonds are fixed-income instruments specifically earmarked to raise money for climate and environmental projects. India is rapidly emerging as a key market for green finance. Recent government initiatives and a growing corporate focus on ESG (Environmental, Social, and Governance) principles have fueled this growth. These bonds are funding projects in renewable energy, clean transportation, and sustainable water management. For investors, green bonds offer a chance to support sustainable development while earning stable, predictable returns, making them an increasingly popular asset class.");
        free2.setAccessLevel("FREE");
        financialDataRepository.save(free2);

        // --- PREMIUM ARTICLES ---
        FinancialData prem1 = new FinancialData();
        prem1.setTitle("Exclusive Deep Dive: Top 5 Undervalued Tech Stocks in the Indian Market");
        prem1.setContent("Our proprietary analysis has identified five technology stocks on the NSE and BSE that are currently trading below their intrinsic value. This report provides a detailed breakdown of each company's financials, management strategy, competitive advantages, and a 24-month price target. We will cover their P/E ratios in comparison to industry averages, their recent innovations in AI and cloud computing, and potential catalysts for growth. This exclusive information is critical for investors looking to capitalize on market inefficiencies before the broader market catches on.");
        prem1.setAccessLevel("PREMIUM");
        financialDataRepository.save(prem1);

        FinancialData prem2 = new FinancialData();
        prem2.setTitle("AI-Powered Predictive Analysis for NIFTY 50 (Next Quarter)");
        prem2.setContent("Using our advanced machine learning models, this report projects the trajectory of the NIFTY 50 index for the upcoming quarter. We analyze thousands of data points, including macroeconomic indicators, foreign institutional investor (FII) flows, options data, and market sentiment. Our model predicts a potential consolidation phase followed by a breakout in the banking and IT sectors. This report includes specific support and resistance levels, key stocks to watch, and sector-specific weighting recommendations for your portfolio.");
        prem2.setAccessLevel("PREMIUM");
        financialDataRepository.save(prem2);

        FinancialData prem3 = new FinancialData();
        prem3.setTitle("Strategic Guide to Real Estate Investment Trusts (REITs) in India");
        prem3.setContent("Real Estate Investment Trusts (REITs) offer a way to invest in large-scale, income-producing real estate without having to buy physical property. This guide provides a comprehensive overview of the currently listed REITs in India, comparing their asset portfolios (commercial, retail, industrial), dividend yields, and management efficiency. We'll discuss the tax implications for investors and provide a strategic framework for allocating a portion of your portfolio to this growing asset class for both capital appreciation and regular income.");
        prem3.setAccessLevel("PREMIUM");
        financialDataRepository.save(prem3);

        FinancialData prem4 = new FinancialData();
        prem4.setTitle("Risk Assessment: The Impact of Global Inflation on the Rupee");
        prem4.setContent("Persistent global inflation presents both risks and opportunities for the Indian Rupee (INR). This in-depth analysis examines the correlation between global commodity prices, particularly crude oil, and the INR's value against the US Dollar. We explore the RBI's potential interventions and the likely impact on import-heavy and export-oriented sectors. This report is essential for businesses and investors with exposure to foreign exchange markets, providing actionable insights to mitigate risk and hedge currency positions effectively.");
        prem4.setAccessLevel("PREMIUM");
        financialDataRepository.save(prem4);
    }
}