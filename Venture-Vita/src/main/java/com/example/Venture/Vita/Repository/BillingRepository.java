package com.example.Venture.Vita.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Venture.Vita.Entity.Billing;

@Repository
public interface BillingRepository extends JpaRepository<Billing , Long> {

}
