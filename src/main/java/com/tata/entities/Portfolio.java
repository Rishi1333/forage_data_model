package com.tata.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "portfolios")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "portfolio_id")
    private Long id;

    @Column(name = "portfolio_name", nullable = false, length = 150)
    private String portfolioName;

    @Column(name = "account_number", nullable = false, unique = true, length = 50)
    private String accountNumber;

    @OneToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PortfolioSecurity> portfolioSecurities = new ArrayList<>();

    public Portfolio() {
    }

    public Portfolio(
            String portfolioName,
            String accountNumber,
            Client client,
            List<PortfolioSecurity> portfolioSecurities
    ) {
        this.portfolioName = portfolioName;
        this.accountNumber = accountNumber;
        setClient(client);
        setPortfolioSecurities(portfolioSecurities);
    }

    public Long getId() {
        return id;
    }

    public String getPortfolioName() {
        return portfolioName;
    }

    public void setPortfolioName(String portfolioName) {
        this.portfolioName = portfolioName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        if (this.client == client) {
            return;
        }

        Client previousClient = this.client;
        this.client = client;

        if (previousClient != null && previousClient.getPortfolio() == this) {
            previousClient.setPortfolio(null);
        }

        if (client != null && client.getPortfolio() != this) {
            client.setPortfolio(this);
        }
    }

    public List<PortfolioSecurity> getPortfolioSecurities() {
        return portfolioSecurities;
    }

    public void setPortfolioSecurities(List<PortfolioSecurity> portfolioSecurities) {
        this.portfolioSecurities.clear();
        if (portfolioSecurities != null) {
            for (PortfolioSecurity portfolioSecurity : portfolioSecurities) {
                addPortfolioSecurity(portfolioSecurity);
            }
        }
    }

    public void addPortfolioSecurity(PortfolioSecurity portfolioSecurity) {
        if (portfolioSecurity != null && !portfolioSecurities.contains(portfolioSecurity)) {
            portfolioSecurities.add(portfolioSecurity);
            portfolioSecurity.setPortfolio(this);
        }
    }

    public void removePortfolioSecurity(PortfolioSecurity portfolioSecurity) {
        if (portfolioSecurity != null && portfolioSecurities.remove(portfolioSecurity)) {
            portfolioSecurity.setPortfolio(null);
        }
    }
}
