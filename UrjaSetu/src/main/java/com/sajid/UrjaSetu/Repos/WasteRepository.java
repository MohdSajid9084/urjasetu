package com.sajid.UrjaSetu.Repos;

import com.sajid.UrjaSetu.Model.Waste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WasteRepository extends JpaRepository<Waste, Long> {
    List<Waste> findByTypeContainingIgnoreCase(String type);
    List<Waste> findByFarmerId(Long farmerId);
    List<Waste> findByLocationContainingIgnoreCase(String location);
}
