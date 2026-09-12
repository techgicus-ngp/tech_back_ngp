//package com.nagpurproperty.NagpurProperty.Security;
//
//import com.nagpurproperty.NagpurProperty.DTO.JwtRequest;
//import com.nagpurproperty.NagpurProperty.DTO.JwtResponse;
//import com.nagpurproperty.NagpurProperty.Entity.Accountant;
//import com.nagpurproperty.NagpurProperty.Entity.Admin;
//import com.nagpurproperty.NagpurProperty.Repository.AccountantRepository;
//import com.nagpurproperty.NagpurProperty.Repository.AdminRepository;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.DisabledException;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.HashSet;
//
//
//@Service
//public class JwtService implements UserDetailsService {
//
//    @Autowired
//    private JwtHelper jwtUtil;
//
//    @Autowired
//    private AdminRepository adminDao;
//
//    @Autowired
//    private AuthenticationManager authenticationManager;
//    @Autowired
//    private AccountantRepository accountantRepository;
//
//    public JwtResponse createJwtToken(JwtRequest jwtRequest) throws Exception {
//        String email = jwtRequest.getEmail();
//        String password = jwtRequest.getPassword();
//
//
//        // Authenticate the user
//        authenticate(email, password);
//
//        // Load user details and generate JWT token
//        UserDetails userDetails = loadUserByUsername(email);
//        String newGeneratedToken = jwtUtil.generateToken(userDetails);
//
//        // Check if the email belongs to Admin, Employee, or Supervisor
//        Admin admin = adminDao.findByEmail(email);
//
//
//        if (admin != null) {
//            return new JwtResponse( admin, newGeneratedToken);
//
//        }
//        Accountant accountant = accountantRepository.findByEmail(email);
//        if (accountant != null) {
//            return new JwtResponse(accountant, newGeneratedToken); // You must overload JwtResponse to support Accountant
//        }
//
//        throw new Exception("User not found with email: " + email);
//
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//        if (email == null || email.isEmpty()) {
//            throw new IllegalArgumentException("Email cannot be null or empty");
//        }
//
//        Admin admin = adminDao.findByEmail(email);
//        if (admin != null) {
//            return new org.springframework.security.core.userdetails.User(
//                    admin.getEmail(),
//                    admin.getPassword(),
//                    getAuthorities(admin.getRole())
//            );
//        }
//
//        Accountant accountant = accountantRepository.findByEmail(email);
//        if (accountant != null) {
//            return new org.springframework.security.core.userdetails.User(
//                    accountant.getEmail(),
//                    accountant.getPassword(),
//                    getAuthorities(accountant.getRole())
//            );
//        }
//
//        throw new UsernameNotFoundException("User not found with email: " + email);
//    }
//
//
//
//
//
////    @Override
////    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
////
////        if (email == null || email.isEmpty()) {
////            throw new IllegalArgumentException("Email cannot be null or empty");
////        }
////
////        Admin admin = adminDao.findByEmail(email);
////
////
////        if (admin == null ) {
////            throw new UsernameNotFoundException("User not found with email: " + email);
////        }
////
////
////
////        Collection<GrantedAuthority> authorities = new HashSet<>();
////        String password = null;
////
////        // Add roles and password for Admin
////        if (admin != null) {
////            admin.getRole().forEach(role ->
////                    authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()))
////            );
////            password = admin.getPassword();
////        }
////
////
////
////        return new org.springframework.security.core.userdetails.User(email, password, authorities);
////    }
//
//    private void authenticate(String email, String password) throws Exception {
//        try {
//            authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(email, password)
//            );
//        } catch (DisabledException e) {
//            throw new Exception("USER_DISABLED", e);
//        } catch (BadCredentialsException e) {
//            throw new Exception("INVALID_CREDENTIALS", e);
//        }
//    }
//}

package com.nagpurproperty.NagpurProperty.Security;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerLoginResponse;
import com.nagpurproperty.NagpurProperty.DTO.JwtRequest;
import com.nagpurproperty.NagpurProperty.DTO.JwtResponse;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerLoginResponse;

import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.DriverStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;
import com.nagpurproperty.NagpurProperty.Repository.*;

import com.nagpurproperty.NagpurProperty.helper.EngineerHelper;
import com.nagpurproperty.NagpurProperty.helper.LandHepler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class JwtService implements UserDetailsService {

    @Autowired
    private JwtHelper jwtUtil;

    @Autowired
    private AdminRepository adminDao;

    @Autowired
    private AccountantRepository accountantRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PartnerRepository partnerRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private LandHepler landHepler;

    @Autowired
    private HeadRepository headRepository;

    @Autowired
    private  DriverRepository driverRepository;

    @Autowired
    private EngineerHelper engineerHelper;

    @Autowired
    private  SuperEnginnerRepository superEnginnerRepository;

    @Autowired
    private SuperAdminRepository superAdminRepository;

    private static final Logger logger = LoggerFactory.getLogger(JwtService.class);

    public JwtResponse createJwtToken(JwtRequest jwtRequest) throws Exception {
        String email = jwtRequest.getEmail();
        String password = jwtRequest.getPassword();

        logger.info("email : "+email);
        logger.info("password : "+password);

        // Authenticate the user
        authenticate(email, password);

        logger.info("email and password authenticated correctly.");

        // Load user details and generate JWT token
        UserDetails userDetails = loadUserByUsername(email);

        logger.info("User details is : "+userDetails.getUsername());

        String newGeneratedToken = jwtUtil.generateToken(userDetails);

        logger.info("new generated token is : "+newGeneratedToken);

        // Check user type
        Optional<Admin> optionalAdmin = adminDao.findByEmail(email);
        if (optionalAdmin.isPresent()) {
            Admin admin = optionalAdmin.get();
            return new JwtResponse(admin, newGeneratedToken,null,null,null,null,null, null ,null,null);
        }

        Optional<SuperAdmin> optionalSuperAdmin=superAdminRepository.findByEmail(email);
        if(optionalSuperAdmin.isPresent()){
            SuperAdmin superAdmin=optionalSuperAdmin.get();
            return new JwtResponse(null,newGeneratedToken,null,null,null,null,null,null,null,superAdmin);
        }


        Optional<Accountant> accountantOpt = accountantRepository.findByEmail(email);
        if (accountantOpt.isPresent()) {
            Accountant accountant = accountantOpt.get();
            return new JwtResponse(null,newGeneratedToken, accountant, null,null,null,null,null,null,null);
        }

        Optional<EmployeeRegister> employeeOpt = employeeRepository.findByEmailId(email);
        if (employeeOpt.isPresent()) {
            EmployeeRegister employee = employeeOpt.get();

            if (!employee.getEmployeeStatus().equals(EmployeeStatus.WORKING)){
                throw new BadCredentialsException("Sorry, You are not working with organization that's why we block you.");
            }
            return new JwtResponse(null,newGeneratedToken,null, employee,null ,null,null,null,null ,null);
        }

        Optional<Engineer> engineerOpt = engineerRepository.findByEmail(email);
        if (engineerOpt.isPresent()) {
            Engineer engineer = engineerOpt.get();

            if (!engineer.getEngineerStatus().equals(EmployeeStatus.WORKING)){
                throw new BadCredentialsException("Sorry, You are not working with organization that's why we block you.");
            }
            EngineerLoginResponse engineerResponse = engineerHelper.convertToEngineerLoginResponse(engineer);

            return new JwtResponse(
                    null,
                    newGeneratedToken,
                    null,
                    null,
                    engineerResponse,
                    null,
                    null,
                    null,
                    null,null
            );
        }

        Optional<Head> headOpt = headRepository.findByEmailId(email);
        if (headOpt.isPresent()){
            Head head = headOpt.get();
            return new JwtResponse(null,newGeneratedToken,null,null,null,null,head,null,null,null);
        }

        Optional<Partner> partnerOtp=partnerRepository.findByEmail(email);
        if (partnerOtp.isPresent()){
            Partner partner=partnerOtp.get();
            // Blocked partner check (optional)
            if (partner.getPartnerStatus() == PartnerStatus.BLOCK) {
                throw new BadCredentialsException("Your account has been blocked by Admin");
            }

            PartnerLoginResponse partnerDto = convertToPartnerLoginResponse(partner);

            return new JwtResponse(null,newGeneratedToken,null,null,null, partnerDto,null,null,null,null);
        }


        Optional<Driver> driverOpt = driverRepository.findByEmail(email);
        if (driverOpt.isPresent()) {
            Driver driver = driverOpt.get();
            if (driver.getDriverStatus() == DriverStatus.BLOCK) {
                throw new BadCredentialsException("Your account has been blocked by Admin");
            }
            return new JwtResponse(null, newGeneratedToken, null,null, null, null, null ,driver,null,null);
        }

        Optional<SuperEnginner> superEnginnerOpt = superEnginnerRepository.findByEmail(email);
        if (superEnginnerOpt.isPresent()) {
            SuperEnginner superEnginner = superEnginnerOpt.get();

//            if (superEnginner.getDriverStatus() == DriverStatus.BLOCK) {
//                throw new BadCredentialsException("Your account has been blocked by Admin");
//            }

            return new JwtResponse(
                    null,
                    newGeneratedToken,
                    null,
                    null,
                    null,
                    null,
                    null,
                    null,
                    superEnginner,null
            );
        }


        throw new Exception("User not found with email: " + email);
    }





    public PartnerLoginResponse convertToPartnerLoginResponse(Partner partner) {
        List<LandResponseDto> landDtos = partner.getLands().stream()
                .map(land -> landHepler.convertToDtoForPartnerLogin(land, partner.getId()))
                .collect(Collectors.toList());

        return new PartnerLoginResponse(landDtos, partner.getRole());
    }





    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        return adminDao.findByEmail(email)
                .map(admin -> new MyUserDetails(
                        admin.getId(),
                        admin.getEmail(),
                        admin.getPassword(),
                        getAuthorities(admin.getRole()),
                        true
                )).or(() -> superAdminRepository.findByEmail(email)
                        .map(superAdmin -> new MyUserDetails(
                                superAdmin.getId(),
                                superAdmin.getEmail(),
                                superAdmin.getPassword(),
                                getAuthorities(superAdmin.getRole()),
                                true
                        )))
                .or(() -> superEnginnerRepository.findByEmail(email)
                        .map(superEnginner -> new MyUserDetails(
                                superEnginner.getId(),
                                superEnginner.getEmail(),
                                superEnginner.getPassword(),
                                getAuthorities(superEnginner.getRole()),
                                true
                        )))

                .or(() -> accountantRepository.findByEmail(email)
                        .map(accountant -> new MyUserDetails(
                                accountant.getId(),
                                accountant.getEmail(),
                                accountant.getPassword(),
                                getAuthorities(accountant.getRole()),
                                true
                        )))
                .or(() -> employeeRepository.findByEmailId(email)
                        .map(employee ->{
                            boolean enable = employee.getEmployeeStatus().equals(EmployeeStatus.WORKING) ? true : false;
                            return new MyUserDetails(
                                    employee.getEmployeeId(),
                                    employee.getEmailId(),
                                    employee.getPassword(),
                                    getAuthorities(employee.getRole()),
                                    enable

                            );
                        }))
                .or(()->engineerRepository.findByEmail(email)
                        .map(engineer-> new MyUserDetails(
                                engineer.getId(),
                                engineer.getEmail(),
                                engineer.getPassword(),
                                getAuthorities(engineer.getRole()),
                                true
                        )))


                .or(() -> headRepository.findByEmailId(email)
                        .map(head -> new MyUserDetails(
                                head.getHeadId(),
                                head.getEmailId(),
                                head.getPassword(),
                                getAuthorities(head.getRole()),
                                true)))

                .or(() -> partnerRepository.findByEmail(email)
                        .map(partner -> {
                            boolean enabled = partner.getPartnerStatus().equals(PartnerStatus.BLOCK) ? false:true;
                            return new MyUserDetails(
                                    partner.getId(),
                                    partner.getEmail(),                      // Username
                                    partner.getPassword(),                   // Password
                                    getAuthorities(partner.getRole()),       // Roles
                                    enabled                                  // Enabled/blocked flag
                            );
                        }))
                .or(() -> driverRepository.findByEmail(email)
                        .map(driver -> {
                            boolean enabled = driver.getDriverStatus().equals(DriverStatus.BLOCK) ? false:true;
                            return new MyUserDetails(
                                    driver.getId(),
                                    driver.getEmail(),                      // Username
                                    driver.getPassword(),                   // Password
                                    getAuthorities(driver.getRole()),       // Roles
                                    enabled                                  // Enabled/blocked flag
                            );
                        }))


                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Set<Role> roles) {
        Set<GrantedAuthority> authorities = new HashSet<>();
        for (Role role : roles) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()));
        }
        return authorities;
    }

    private void authenticate(String email, String password) throws Exception {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (DisabledException e) {
            throw new Exception("USER_DISABLED", e);
        } catch (BadCredentialsException e) {
            throw new Exception("INVALID_CREDENTIALS", e);
        }
    }
}
