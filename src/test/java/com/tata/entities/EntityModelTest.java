package com.tata.entities;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class EntityModelTest {

    @Test
    void entityRelationshipsStayConnected() {
        FinancialAdvisor advisor = new FinancialAdvisor(
                "Avery",
                "Stone",
                "avery.stone@example.com",
                "555-1000",
                new ArrayList<>()
        );

        SecurityCategory category = new SecurityCategory(
                "Equities",
                "Publicly traded equity securities",
                new ArrayList<>()
        );

        Security security = new Security("AAPL", "Apple Inc.", category);
        category.addSecurity(security);

        Portfolio portfolio = new Portfolio(
                "Retirement Portfolio",
                "ACCT-1001",
                null,
                new ArrayList<>()
        );

        Client client = new Client(
                "Jordan",
                "Lee",
                "jordan.lee@example.com",
                "555-2000",
                advisor,
                portfolio
        );
        advisor.addClient(client);

        PortfolioSecurity holding = new PortfolioSecurity(
                portfolio,
                security,
                new BigDecimal("25.5000"),
                new BigDecimal("189.3400"),
                LocalDate.of(2026, 1, 15)
        );
        portfolio.addPortfolioSecurity(holding);

        assertEquals(1, advisor.getClients().size());
        assertSame(advisor, client.getFinancialAdvisor());
        assertSame(client, portfolio.getClient());
        assertSame(portfolio, client.getPortfolio());
        assertEquals(1, portfolio.getPortfolioSecurities().size());
        assertSame(portfolio, holding.getPortfolio());
        assertSame(security, holding.getSecurity());
        assertSame(category, security.getSecurityCategory());
        assertEquals(1, category.getSecurities().size());
    }
}
