package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.WatchListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository //this is an interface the spring will find it eventually but that is harmless so.
public interface WatchListRepository extends JpaRepository<WatchListItem, Long> {

    List<WatchListItem> findByUsername(String username);
    boolean existsByUsernameAndSymbolIgnoreCase(String username, String symbol);
    Optional<WatchListItem> findByUsernameAndSymbolIgnoreCase(String username, String symbol);
}
