package com.dms.config;



import com.dms.Entity.Device;
import com.dms.Entity.User;
import com.dms.repository.DeviceRepository;
import com.dms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create default users if not exist
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            userRepository.save(admin);
            System.out.println("✅ Admin user created: username=admin, password=admin123");
        }

        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(User.Role.USER);
            userRepository.save(user);
            System.out.println("✅ Regular user created: username=user, password=user123");
        }

        // Create sample devices if not exist
        if (deviceRepository.count() == 0) {
            Device device1 = new Device();
            device1.setName("Router-01");
            device1.setIpAddress("192.168.1.1");
            device1.setType("Router");
            device1.setLocation("Data Center A");
            device1.setStatus(Device.Status.UP);
            deviceRepository.save(device1);

            Device device2 = new Device();
            device2.setName("Switch-Core-01");
            device2.setIpAddress("192.168.1.2");
            device2.setType("Switch");
            device2.setLocation("Data Center A");
            device2.setStatus(Device.Status.UP);
            deviceRepository.save(device2);

            Device device3 = new Device();
            device3.setName("Firewall-01");
            device3.setIpAddress("192.168.1.3");
            device3.setType("Firewall");
            device3.setLocation("Data Center B");
            device3.setStatus(Device.Status.DOWN);
            deviceRepository.save(device3);

            Device device4 = new Device();
            device4.setName("Server-Web-01");
            device4.setIpAddress("192.168.1.10");
            device4.setType("Server");
            device4.setLocation("Data Center A");
            device4.setStatus(Device.Status.UP);
            deviceRepository.save(device4);

            Device device5 = new Device();
            device5.setName("Server-DB-01");
            device5.setIpAddress("192.168.1.11");
            device5.setType("Server");
            device5.setLocation("Data Center B");
            device5.setStatus(Device.Status.DOWN);
            deviceRepository.save(device5);

            System.out.println("✅ Sample devices created successfully");
        }
    }
}
