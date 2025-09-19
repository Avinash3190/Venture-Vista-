package com.example.Venture.Vita.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Venture.Vita.Entity.TourPackage;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage , Long> {

}
