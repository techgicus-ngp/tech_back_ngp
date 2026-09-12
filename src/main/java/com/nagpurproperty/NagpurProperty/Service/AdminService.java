package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.EngineerDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerResponse;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.DriverStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.EngineerMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.Security.JwtHelper;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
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

    @Autowired
    private SuperAdminRepository superAdminRepository;

    @Autowired
    private EngineerMapper engineerMapper;

    @Autowired
    private WelfareService welfareService;

//    @Autowired
//    private firebaseStorageService firebaseStorageService;

      @Autowired
      private FirebaseStorageService firebaseStorageService;
      
//      @Autowired
//      private FileService fileService;

    private static final Logger logger = LoggerFactory.getLogger(AdminService.class);

    public void initRoleAndUser() {
        // Create roles
        if (!roleDao.existsById("Admin")) {
            Role adminRole = new Role();
            adminRole.setRoleName("Admin");
            adminRole.setRoleDescription("Admin role");
            roleDao.save(adminRole);
        }
        if (!roleDao.existsById("SuperAdmin")) {
            Role superAdminRole = new Role();
            superAdminRole.setRoleName("SuperAdmin");
            superAdminRole.setRoleDescription("SuperAdmin role");
            roleDao.save(superAdminRole);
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
      int userEmailexit=  adminDao.existsByUserEmailInUserRole(admin.getEmail());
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

    public SuperAdmin registerSuperAdmin(SuperAdmin superAdmin) {
        int userEmailexit= superAdminRepository.existsByUserEmailInUserRole(superAdmin.getEmail());
        if(userEmailexit==1){
            throw new RuntimeException("Email AllReady exit");
        }
        Role role = roleDao.findById("SuperAdmin").get();
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);
        superAdmin.setRole(userRoles);
        superAdmin.setPassword(getEncodedPassword(superAdmin.getPassword()));
        superAdmin.setGender(superAdmin.getGender());
        superAdminRepository.save(superAdmin);
        return superAdmin;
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

    public EngineerResponse registerEngineer(EngineerDto dto, MultipartFile aadharCard,MultipartFile resume) throws IOException {
        int emailExists = engineerRepository.existsByUserEmailInUserRole(dto.getEmail());
        if (emailExists == 1) {
            throw new DuplicateRecordException("Email already exists");
        }

        String aadharCardStr = null;
        String resumeStr = null;

        if (aadharCard !=null && !aadharCard.isEmpty()){
            aadharCardStr = firebaseStorageService.uploadFile(aadharCard);
        }

        if (resume !=null && !resume.isEmpty()){
            resumeStr = firebaseStorageService.uploadFile(resume);
        }


        Role role = roleDao.findById("Engineer")
                .orElseThrow(() -> new ResourceNotFoundException("Role 'Engineer' not found"));

        logger.info("role find out");

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        logger.info("role add");

        Engineer engineer = engineerMapper.toEntity(dto);

        logger.info("Engineer  : "+engineer);

        engineer.setRole(roles);

        logger.info("Engineer role set ");

        engineer.setSalaryPerDay(
                dto.getSalaryPerMonth()
                        .divide(BigDecimal.valueOf(30), 2, RoundingMode.HALF_UP)
        );
        engineer.setEngineerStatus(EmployeeStatus.WORKING);
        engineer.setPassword(passwordEncoder.encode(dto.getPassword()));

        // FIXED: explicitly set lastWorkingDate to null on registration
        // so attendance queries correctly treat them as active
        engineer.setLastWorkingDate(null);
        engineer.setAadharCardStr(aadharCardStr);
        engineer.setResumeStr(resumeStr);

        Engineer saved = engineerRepository.save(engineer);

        if (saved.getWelfareBalance() != null
                && saved.getWelfareBalance().compareTo(BigDecimal.ZERO) > 0) {

            welfareService.createOpeningBalanceTransaction(
                    saved,
                    saved.getWelfareBalance()
            );
        }

        logger.info("Engineer save : "+saved);

        EngineerResponse response = engineerMapper.toResponse(saved);
        attachSignedUrls(saved,response);

        return  response;
    }

    public List<EngineerResponse> getAllEngineers() {
        return engineerRepository.findAll()
                .stream()
                .map(engineer -> {
                    EngineerResponse response = engineerMapper.toResponse(engineer);
                    attachSignedUrls(engineer,response);

                    return  response;
                })
                .toList();
    }

    public List<EngineerResponse> getAllWorkingEngineers() {
        return engineerRepository.findAllByEngineerStatus(EmployeeStatus.WORKING)
                .stream()
                .map(engineer -> {
                    EngineerResponse response = engineerMapper.toResponse(engineer);
                    attachSignedUrls(engineer,response);

                    return  response;
                })
                .toList();
    }

    public EngineerResponse getEngineerById(Long engineerId) {
        Engineer engineer = findEngineerOrThrow(engineerId);
        EngineerResponse response = engineerMapper.toResponse(engineer);
        attachSignedUrls(engineer,response);

        return  response;
    }

    public EngineerResponse updateEngineer(Long engineerId, EngineerDto request, EmployeeStatus status,MultipartFile aadharCard,MultipartFile resume) throws IOException {
        Engineer engineer = findEngineerOrThrow(engineerId);

        String aadharCardStr = null;
        String resumeStr = null;

        if (aadharCard !=null && !aadharCard.isEmpty()){
            aadharCardStr =firebaseStorageService.uploadFile(aadharCard);
        }

        if (resume !=null && !resume.isEmpty()){
            resumeStr =firebaseStorageService.uploadFile(resume);
        }

        engineer.setName(request.getName());
        engineer.setEmail(request.getEmail());
        engineer.setPhoneNumber(request.getPhoneNumber());
        engineer.setAddress(request.getAddress());
        engineer.setDesignation(request.getDesignation());
        engineer.setDateOfJoining(request.getDateOfJoining());
        engineer.setDateOfBirth(request.getDateOfBirth());
        engineer.setSalaryPerMonth(request.getSalaryPerMonth());
        engineer.setSalaryPerDay(
                request.getSalaryPerMonth()
                        .divide(BigDecimal.valueOf(30), 2, RoundingMode.HALF_UP)
        );
        engineer.setEmergencyContact(request.getEmergencyContact());
        engineer.setAadharNumber(request.getAadharNumber());
        engineer.setPanNumber(request.getPanNumber());
        engineer.setBloodGroup(request.getBloodGroup());
        engineer.setEngineerStatus(status);
        engineer.setAadharCardStr(aadharCardStr);
        engineer.setResumeStr(resumeStr);

        // FIXED: when status changes to RESIGNED or TERMINATED,
        // set lastWorkingDate from request if provided,
        // otherwise default to today so attendance queries work correctly
        if (status == EmployeeStatus.WORKING) {
            engineer.setLastWorkingDate(null);
        } else {
            // Use date from request if provided, else default to today
            engineer.setLastWorkingDate(
                    request.getLastWorkingDate() != null
                            ? request.getLastWorkingDate()
                            : LocalDate.now(ZoneId.of("Asia/Kolkata"))
            );
        }

        BigDecimal oldWelfare = engineer.getWelfareBalance();
        BigDecimal newWelfare = request.getWelfareBalance();

        // Handle welfare change
        if (newWelfare != null && newWelfare.compareTo(oldWelfare) != 0) {
            welfareService.updateWelfareBalance(engineer, newWelfare);
        } else {
            engineerRepository.save(engineer);
        }

        EngineerResponse response = engineerMapper.toResponse(engineer);
        attachSignedUrls(engineer,response);

        return  response;


    }

    public EngineerResponse updateEngineerStatus(Long engineerId, EmployeeStatus status) {
        Engineer engineer = findEngineerOrThrow(engineerId);
        engineer.setEngineerStatus(status);

        // FIXED: auto-set lastWorkingDate when marking as resigned/terminated
        if (status == EmployeeStatus.WORKING) {
            engineer.setLastWorkingDate(null);
        } else {
            // Only set if not already set (don't overwrite a past date)
            if (engineer.getLastWorkingDate() == null) {
                engineer.setLastWorkingDate(LocalDate.now(ZoneId.of("Asia/Kolkata")));
            }
        }
        EngineerResponse response = engineerMapper.toResponse(engineerRepository.save(engineer));
        attachSignedUrls(engineer,response);

        return  response;
    }

    public List<EngineerResponse> getEngineersByStatus(EmployeeStatus status) {
        return engineerRepository.findAllByEngineerStatus(status)
                .stream()
                .map(engineer -> {
                    EngineerResponse response = engineerMapper.toResponse(engineer);
                    attachSignedUrls(engineer,response);

                    return  response;
                })
                .toList();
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


    private Engineer findEngineerOrThrow(Long engineerId) {
        return engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Engineer not found with id: " + engineerId));
    }

    private void attachSignedUrls(Engineer engineer, EngineerResponse response) {

        if (engineer.getAadharCardStr() != null) {
            response.setAadharCardStr(
                    firebaseStorageService.generateSignedUrl(engineer.getAadharCardStr())
            );
        }

        if (engineer.getResumeStr() != null) {
            response.setResumeStr(
                    firebaseStorageService.generateSignedUrl(engineer.getResumeStr())
            );
        }
    }

}
