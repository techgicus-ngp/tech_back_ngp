package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.EngineerDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.DriverStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.Security.JwtHelper;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AdminService {
    @Autowired
    private RoleDao roleDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AdminRepository adminDao;

    @Autowired
    private AccountantRepository accountantRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private PartnerRepository partnerRepository;
    @Autowired
    private EngineerRepository engineerRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private EmployeeRegisterRepository employeeRegisterRepository;
    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;

    private static final Logger logger = LoggerFactory.getLogger(AdminService.class);

    public void initRoleAndUser() {
        // Create roles
        if (!roleDao.existsById("Admin")) {
            Role adminRole = new Role();
            adminRole.setRoleName("Admin");
            adminRole.setRoleDescription("Admin role");
            roleDao.save(adminRole);
        }
        if (!roleDao.existsById("Accountant")) {
            Role accountantRole = new Role();
            accountantRole.setRoleName("Accountant");
            accountantRole.setRoleDescription("Accountant role");
            roleDao.save(accountantRole);
        }
        if (!roleDao.existsById("Employee")) {
            Role employeeRole = new Role();
            employeeRole.setRoleName("Employee");
            employeeRole.setRoleDescription("Employee role");
            roleDao.save(employeeRole);
        }
        if (!roleDao.existsById("Partner")) {
            Role partnerRole = new Role();
            partnerRole.setRoleName("Partner");
            partnerRole.setRoleDescription("Partner role");
            roleDao.save(partnerRole);
        }
        if(!roleDao.existsById("Engineer")){
            Role engineerRole=new Role();
            engineerRole.setRoleName("Engineer");
            engineerRole.setRoleDescription("Engineer role");
            roleDao.save(engineerRole);
        }
        if(!roleDao.existsById("Head")){
            Role employeeRole = new Role();
            employeeRole.setRoleName("Head");
            employeeRole.setRoleDescription("Head role");
            roleDao.save(employeeRole);
        }
        if(!roleDao.existsById("Driver")){
            Role driverRole=new Role();
            driverRole.setRoleName("Driver");
            driverRole.setRoleDescription("Driver role");
            roleDao.save(driverRole);
        }
        if(!roleDao.existsById("SuperEngineer")){
            Role superEngineerRole=new Role();
            superEngineerRole.setRoleName("SuperEngineer");
            superEngineerRole.setRoleDescription("SuperEngineerr role");
            roleDao.save(superEngineerRole);
        }
    }
    public Admin registerAdmin(Admin admin) {
      Long userEmailexit=  adminDao.existsByUserEmailInUserRole(admin.getEmail());
      if(userEmailexit==1){
          throw new RuntimeException("Email AllReady exit");
      }
        Role role = roleDao.findById("Admin").get();
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);
        admin.setRole(userRoles);
        admin.setPassword(getEncodedPassword(admin.getPassword()));
        admin.setGender(admin.getGender());
        adminDao.save(admin);
        return admin;
    }

    public Driver registerDriver(Driver driver) {
        int userEmailexit=  driverRepository.existsByUserEmailInUserRole(driver.getEmail());
        if(userEmailexit==1){
            throw new RuntimeException("Email AllReady exit");
        }

        Role role= roleDao.findById("Driver").get();
        Set<Role> driverRole= new HashSet<>();
        driverRole.add(role);
        driver.setRole(driverRole);
        driver.setPassword(getEncodedPassword(driver.getPassword()));
        driver.setDriverStatus(DriverStatus.ACTIVE);
        driverRepository.save(driver);
        return driver;
    }
    public String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }

    public Accountant registerAccountant(Accountant accountant) {
        int userEmailexit= accountantRepository.existsByUserEmailInUserRole(accountant.getEmail());
        if(userEmailexit==1){
            throw new RuntimeException("Email AllReady exit");
        }
        Role role = roleDao.findById("Accountant").get();
        Set<Role> accountantRoles = new HashSet<>();
        accountantRoles.add(role);
        accountant.setRole(accountantRoles);
        accountant.setPassword(getEncodedPassword(accountant.getPassword()));
        accountantRepository.save(accountant);
        return accountant;
    }



    public Partner registerPartner(PartnerDto dto) {
        int userEmailexit = partnerRepository.existsByUserEmailInUserRole(dto.getEmail());
        if(userEmailexit > 0){
            throw new RuntimeException("Email Already exists");
        }

        Partner partner = new Partner();
        partner.setName(dto.getName());
        partner.setCity(dto.getCity());
        partner.setPhoneNumber(dto.getPhoneNumber());
        partner.setAddhar_number(dto.getAddharNumber());
        partner.setEmail(dto.getEmail());
        partner.setPassword(getEncodedPassword(dto.getPassword()));
        partner.setPartnerStatus(PartnerStatus.ACTIVE);

        Role role = roleDao.findById("Partner").orElseThrow(() -> new RuntimeException("Role not found"));
        partner.setRole(Set.of(role));

        return partnerRepository.save(partner);
    }

    public void generateResetToken(String email) {
        logger.info("Attempting to generate reset token for email: {}", email);
        Object user = findUserByEmail(email);
        if (user == null) {
            logger.warn("User not found for email: {}", email);
            throw new EntityNotFoundException("User not found");
        }

        String code = String.format("%04d", new Random().nextInt(10000)); // 4-digit code
        setResetTokenAndExpiry(user, code);
        saveUser(user);

        String recipientEmail = getEmail(user);
        logger.info("Sending reset code to: {} (code: {})", recipientEmail, code);
        emailService.sendEmail(
                recipientEmail,
                "Reset Password Code",
                "Your password reset code is: " + code + "\nThis code is valid for 30 minutes."
        );
    }

    public void resetPassword(String token, String newPassword) {
        logger.info("Attempting to reset password using token: {}", token);
        Object user = findUserByResetToken(token);
        if (user == null || isTokenExpired(user)) {
            logger.warn("Invalid or expired reset token: {}", token);
            throw new IllegalStateException("Invalid or expired code");
        }

        setPassword(user, newPassword);
        clearToken(user);
        saveUser(user);
        logger.info("Password reset successful for user: {}", getEmail(user));
    }

    // ============================= FIND METHODS =============================

    private Object findUserByEmail(String email) {
        logger.debug("Searching user by email: {}", email);
        return adminDao.findByEmail(email).<Object>map(u -> u)
                .or(() -> employeeRegisterRepository.findByEmailId(email).map(u -> u))
                .or(() -> accountantRepository.findByEmail(email).map(u -> u))
                .or(() -> driverRepository.findByEmail(email).map(u -> u))
                .or(() -> engineerRepository.findByEmail(email).map(u -> u))
                .or(() -> partnerRepository.findByEmail(email).map(u -> u))
                .orElse(null);
    }

    private Object findUserByResetToken(String token) {
        logger.debug("Searching user by reset token: {}", token);

        return adminDao.findByResetToken(token).<Object>map(u -> u)
                .or(() -> employeeRegisterRepository.findByResetToken(token).map(u -> u))
                .or(() -> accountantRepository.findByResetToken(token).map(u -> u))
                .or(() -> driverRepository.findByResetToken(token).map(u -> u))
                .or(() -> engineerRepository.findByResetToken(token).map(u -> u))
                .or(() -> partnerRepository.findByResetToken(token).map(u -> u))
                .orElse(null);
    }

    // ============================= UTIL METHODS =============================

    private String getEmail(Object user) {
        if (user instanceof Admin admin) return admin.getEmail();
        if (user instanceof EmployeeRegister emp) return emp.getEmailId();
        if (user instanceof Accountant acc) return acc.getEmail();
        if (user instanceof Driver driver) return driver.getEmail();
        if (user instanceof Engineer eng) return eng.getEmail();
        if (user instanceof Partner partner) return partner.getEmail();
        throw new IllegalArgumentException("Unknown user type");
    }

    private void setResetTokenAndExpiry(Object user, String token) {
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(30);
        logger.debug("Setting reset token and expiry for user");

        if (user instanceof Admin admin) {
            admin.setResetToken(token); admin.setTokenExpiry(expiry);
        } else if (user instanceof EmployeeRegister emp) {
            emp.setResetToken(token); emp.setTokenExpiry(expiry);
        } else if (user instanceof Accountant acc) {
            acc.setResetToken(token); acc.setTokenExpiry(expiry);
        } else if (user instanceof Driver driver) {
            driver.setResetToken(token); driver.setTokenExpiry(expiry);
        } else if (user instanceof Engineer eng) {
            eng.setResetToken(token); eng.setTokenExpiry(expiry);
        } else if (user instanceof Partner partner) {
            partner.setResetToken(token); partner.setTokenExpiry(expiry);
        }
    }

    private boolean isTokenExpired(Object user) {
        LocalDateTime now = LocalDateTime.now();
        if (user instanceof Admin admin) return admin.getTokenExpiry().isBefore(now);
        if (user instanceof EmployeeRegister emp) return emp.getTokenExpiry().isBefore(now);
        if (user instanceof Accountant acc) return acc.getTokenExpiry().isBefore(now);
        if (user instanceof Driver driver) return driver.getTokenExpiry().isBefore(now);
        if (user instanceof Engineer eng) return eng.getTokenExpiry().isBefore(now);
        if (user instanceof Partner partner) return partner.getTokenExpiry().isBefore(now);
        throw new IllegalArgumentException("Unknown user type");
    }

    private void setPassword(Object user, String newPassword) {
        String encoded = new BCryptPasswordEncoder().encode(newPassword);
        if (user instanceof Admin admin) admin.setPassword(encoded);
        else if (user instanceof EmployeeRegister emp) emp.setPassword(encoded);
        else if (user instanceof Accountant acc) acc.setPassword(encoded);
        else if (user instanceof Driver driver) driver.setPassword(encoded);
        else if (user instanceof Engineer eng) eng.setPassword(encoded);
        else if (user instanceof Partner partner) partner.setPassword(encoded);
    }

    private void clearToken(Object user) {
        if (user instanceof Admin admin) {
            admin.setResetToken(null); admin.setTokenExpiry(null);
        } else if (user instanceof EmployeeRegister emp) {
            emp.setResetToken(null); emp.setTokenExpiry(null);
        } else if (user instanceof Accountant acc) {
            acc.setResetToken(null); acc.setTokenExpiry(null);
        } else if (user instanceof Driver driver) {
            driver.setResetToken(null); driver.setTokenExpiry(null);
        } else if (user instanceof Engineer eng) {
            eng.setResetToken(null); eng.setTokenExpiry(null);
        } else if (user instanceof Partner partner) {
            partner.setResetToken(null); partner.setTokenExpiry(null);
        }
    }

    private void saveUser(Object user) {
        if (user instanceof Admin admin) adminDao.save(admin);
        else if (user instanceof EmployeeRegister emp) employeeRegisterRepository.save(emp);
        else if (user instanceof Accountant acc) accountantRepository.save(acc);
        else if (user instanceof Driver driver) driverRepository.save(driver);
        else if (user instanceof Engineer eng) engineerRepository.save(eng);
        else if (user instanceof Partner partner) partnerRepository.save(partner);
    }



//    public void generateResetToken(String email) {
//        logger.info("Attempting to generate reset token for email: {}", email);
//        Object user = findUserByEmail(email);
//        if (user == null) {
//            logger.warn("User not found for email: {}", email);
//            throw new EntityNotFoundException("User not found");
//        }
//
//        String code = String.format("%04d", new Random().nextInt(10000)); // 4-digit code
//        setResetTokenAndExpiry(user, code);
//        saveUser(user);
//
//        String recipientEmail = getEmail(user);
//        logger.info("Sending reset code to: {} (code: {})", recipientEmail, code);
//        emailService.sendEmail(recipientEmail, "Reset Password Code",
//                "Your password reset code is: " + code + "\nThis code is valid for 30 minutes.");
//    }
//
//    public void resetPassword(String token, String newPassword) {
//        logger.info("Attempting to reset password using token: {}", token);
//        Object user = findUserByResetToken(token);
//        if (user == null || isTokenExpired(user)) {
//            logger.warn("Invalid or expired reset token: {}", token);
//            throw new IllegalStateException("Invalid or expired code");
//        }
//
//        setPassword(user, newPassword);
//        clearToken(user);
//        saveUser(user);
//        logger.info("Password reset successful for user: {}", getEmail(user));
//    }
//
//    private Object findUserByEmail(String email) {
//        logger.debug("Searching user by email: {}", email);
//        return adminDao.findByEmail(email)
//                .<Object>map(user -> user)
//                .or(() -> employeeRegisterRepository.findByEmailId(email).map(user -> user))
//                .or(() -> accountantRepository.findByEmail(email).map(user -> user))
//                .orElse(null);
//    }
//
////    private Object findUserByResetToken(String token) {
////        logger.debug("Searching user by reset token: {}", token);
////        return adminDao.findByResetToken(token)
////                .<Object>map(user -> user)
////                .or(() -> employeeRepository.findByResetToken(token).map(user -> user))
////                .or(() -> accountantRepository.findByResetToken(token).map(user -> user))
////                .orElse(null);
////    }
//private Object findUserByResetToken(String token) {
//    logger.debug("Searching user by reset token: {}", token);
//
//    Optional<Admin> admin = adminDao.findByResetToken(token);
//    if (admin.isPresent()) {
//        logger.info("Reset token matched Admin: {}", admin.get().getEmail());
//        return admin.get();
//    }
//
//    Optional<EmployeeRegister> employee = employeeRegisterRepository.findByResetToken(token);
//    if (employee.isPresent()) {
//        logger.info("Reset token matched Employee: {}", employee.get().getEmailId());
//        return employee.get();
//    }
//
//    Optional<Accountant> accountant = accountantRepository.findByResetToken(token);
//    if (accountant.isPresent()) {
//        logger.info("Reset token matched Accountant: {}", accountant.get().getEmail());
//        return accountant.get();
//    }
//
//    logger.warn("No user found with reset token: {}", token);
//    return null;
//}
//
//
//    private String getEmail(Object user) {
//        if (user instanceof Admin) return ((Admin) user).getEmail();
//        if (user instanceof EmployeeRegister) return ((EmployeeRegister) user).getEmailId();
//        if (user instanceof Accountant) return ((Accountant) user).getEmail();
//        throw new IllegalArgumentException("Unknown user type");
//    }
//
//    private void setResetTokenAndExpiry(Object user, String token) {
//        LocalDateTime expiry = LocalDateTime.now().plusMinutes(30);
//        logger.debug("Setting reset token and expiry for user");
//
//        if (user instanceof Admin admin) {
//            admin.setResetToken(token);
//            admin.setTokenExpiry(expiry);
//        } else if (user instanceof Employee employee) {
//            employee.setResetToken(token);
//            employee.setTokenExpiry(expiry);
//        } else if (user instanceof Accountant accountant) {
//            accountant.setResetToken(token);
//            accountant.setTokenExpiry(expiry);
//        }
//    }
//
//    private boolean isTokenExpired(Object user) {
//        boolean expired;
//        if (user instanceof Admin admin) expired = admin.getTokenExpiry().isBefore(LocalDateTime.now());
//        else if (user instanceof EmployeeRegister employee) expired = employee.getTokenExpiry().isBefore(LocalDateTime.now());
//        else if (user instanceof Accountant accountant) expired = accountant.getTokenExpiry().isBefore(LocalDateTime.now());
//        else throw new IllegalArgumentException("Unknown user type");
//
//        logger.debug("Token expired check for user: {} -> {}", getEmail(user), expired);
//        return expired;
//    }
//
//    private void setPassword(Object user, String newPassword) {
//        String encoded = new BCryptPasswordEncoder().encode(newPassword);
//        logger.debug("Encoding new password and setting for user");
//
//        if (user instanceof Admin admin) admin.setPassword(encoded);
//        else if (user instanceof EmployeeRegister employee) employee.setPassword(encoded);
//        else if (user instanceof Accountant accountant) accountant.setPassword(encoded);
//    }
//
//    private void clearToken(Object user) {
//        logger.debug("Clearing reset token for user");
//
//        if (user instanceof Admin admin) {
//            admin.setResetToken(null);
//            admin.setTokenExpiry(null);
//        } else if (user instanceof EmployeeRegister employee) {
//            employee.setResetToken(null);
//            employee.setTokenExpiry(null);
//        } else if (user instanceof Accountant accountant) {
//            accountant.setResetToken(null);
//            accountant.setTokenExpiry(null);
//        }
//    }
//
//    private void saveUser(Object user) {
//        logger.debug("Saving user to repository");
//
//        if (user instanceof Admin admin) adminDao.save(admin);
//        else if (user instanceof EmployeeRegister employee) employeeRepository.save(employee);
//        else if (user instanceof Accountant accountant) accountantRepository.save(accountant);
//    }


    public Partner getPartnerById(Long id) {
        return partnerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner not found with id: " + id));
    }

    public Partner updatePartner(Long id, PartnerDto dto) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner not found with id: " + id));

        // Check if new email exists in another partner
   //     Long emailExists = partnerRepository.existsByUserEmailInUserRole(dto.getEmail());

        int userEmailexit = partnerRepository.existsByUserEmailInUserRole(dto.getEmail());
//        if(userEmailexit > 0){
//            throw new RuntimeException("Email Already exists");
//        }

        if (!partner.getEmail().equals(dto.getEmail()) && userEmailexit >1) {
            throw new RuntimeException("Email already exists");
        }

        // Update fields
        partner.setName(dto.getName());
        partner.setCity(dto.getCity());
        partner.setPhoneNumber(dto.getPhoneNumber());
        partner.setAddhar_number(dto.getAddharNumber());
        partner.setEmail(dto.getEmail());

        // Optional: re-encode password if updated
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            partner.setPassword(getEncodedPassword(dto.getPassword()));
        }

        return partnerRepository.save(partner);
    }

    public Engineer registerEngineer(EngineerDto dto) {
        int emailExists = engineerRepository.existsByUserEmailInUserRole(dto.getEmail());
        if (emailExists == 1) {
            throw new RuntimeException("Email already exists");
        }

        Engineer engineer = new Engineer();
        engineer.setName(dto.getName());
        engineer.setEmail(dto.getEmail());
        engineer.setPassword(getEncodedPassword(dto.getPassword()));

        Role role = roleDao.findById("Engineer").orElseThrow(() -> new RuntimeException("Role not found"));
        engineer.setRole(Set.of(role));

        return engineerRepository.save(engineer);
    }

    public List<Engineer> getAllEngineers() {
        return engineerRepository.findAll();
    }

    public Engineer updateEngineer(Long id, EngineerDto dto) {
        Engineer engineer = engineerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Engineer not found"));

        engineer.setName(dto.getName());
        engineer.setEmail(dto.getEmail());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            engineer.setPassword(getEncodedPassword(dto.getPassword()));
        }

        if (dto.getRoleName() != null) {
            Role role = roleDao.findById(dto.getRoleName())
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            engineer.setRole(Set.of(role));
        }

        return engineerRepository.save(engineer);
    }


    public SuperEnginner registerSuperEnginner(SuperEnginner superEnginner) {
        int emailExists = superEnginnerRepository.existsByUserEmailInUserRole(superEnginner.getEmail());
        if (emailExists == 1) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleDao.findById("SuperEngineer").get();
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);
        superEnginner.setRole(userRoles);
        superEnginner.setPassword(getEncodedPassword(superEnginner.getPassword()));
        superEnginner.setGender(superEnginner.getGender());
        superEnginnerRepository.save(superEnginner);
        return superEnginner;
    }
}
