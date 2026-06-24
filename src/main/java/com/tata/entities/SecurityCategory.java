package com.tata.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "security_categories")
public class SecurityCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "security_category_id")
    private Long id;

    @Column(name = "category_name", nullable = false, unique = true, length = 150)
    private String categoryName;

    @Column(name = "category_description", nullable = false, length = 500)
    private String categoryDescription;

    @OneToMany(mappedBy = "securityCategory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Security> securities = new ArrayList<>();

    public SecurityCategory() {
    }

    public SecurityCategory(String categoryName, String categoryDescription, List<Security> securities) {
        this.categoryName = categoryName;
        this.categoryDescription = categoryDescription;
        setSecurities(securities);
    }

    public Long getId() {
        return id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = categoryDescription;
    }

    public List<Security> getSecurities() {
        return securities;
    }

    public void setSecurities(List<Security> securities) {
        this.securities.clear();
        if (securities != null) {
            for (Security security : securities) {
                addSecurity(security);
            }
        }
    }

    public void addSecurity(Security security) {
        if (security != null && !securities.contains(security)) {
            securities.add(security);
            security.setSecurityCategory(this);
        }
    }

    public void removeSecurity(Security security) {
        if (security != null && securities.remove(security)) {
            security.setSecurityCategory(null);
        }
    }
}
