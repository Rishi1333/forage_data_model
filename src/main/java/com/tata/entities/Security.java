package com.tata.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "securities")
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "security_id")
    private Long id;

    @Column(name = "ticker_symbol", nullable = false, unique = true, length = 25)
    private String tickerSymbol;

    @Column(name = "security_name", nullable = false, length = 200)
    private String securityName;

    @ManyToOne(optional = false)
    @JoinColumn(name = "security_category_id", nullable = false)
    private SecurityCategory securityCategory;

    public Security() {
    }

    public Security(String tickerSymbol, String securityName, SecurityCategory securityCategory) {
        this.tickerSymbol = tickerSymbol;
        this.securityName = securityName;
        this.securityCategory = securityCategory;
    }

    public Long getId() {
        return id;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getSecurityName() {
        return securityName;
    }

    public void setSecurityName(String securityName) {
        this.securityName = securityName;
    }

    public SecurityCategory getSecurityCategory() {
        return securityCategory;
    }

    public void setSecurityCategory(SecurityCategory securityCategory) {
        this.securityCategory = securityCategory;
    }
}
