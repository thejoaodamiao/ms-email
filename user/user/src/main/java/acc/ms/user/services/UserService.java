package acc.ms.user.services;

import acc.ms.user.models.UserModel;
import acc.ms.user.producers.UserProducer;
import acc.ms.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    final UserRepository userRepository;
    final UserProducer userProducer;

    public UserService(UserRepository userRepository, UserProducer userProducer) {

        this.userRepository = userRepository;
        this.userProducer =  userProducer;
    }

    @Transactional
    public UserModel save(UserModel userModel){
        userModel = userRepository.save(userModel);
        userProducer.publishMessageEmail(userModel);
        return userModel;

    }

}
