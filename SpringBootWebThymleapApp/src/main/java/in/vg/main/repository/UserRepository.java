package in.vg.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.vg.main.entities.User;

public interface UserRepository extends JpaRepository<User,Integer>
{
	
}
