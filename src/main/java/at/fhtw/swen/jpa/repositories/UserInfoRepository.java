package at.fhtw.swen.jpa.repositories;

import at.fhtw.swen.jpa.entities.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    Optional<List<UserInfo>> findByUsernameAndPassword(String name, String password);
}
