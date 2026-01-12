package com.example.demo.serviceimpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.converters.ObjectConverter;
import com.example.demo.dto.BaseDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.UserEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public UserDto registerUser(UserDto userDto) {
		log.info("UserService Started ---> RegisterUser");
		UserDto userDtos = new UserDto();
		try {
			UserEntity existingUser = userRepo.findByMobile(userDto.getMobile());
			if (existingUser != null) {
				userDtos.setStatusCode(ErrorCodeDescription.ERROR_DUPLICATE_MOBILE_NO.getErrorCode());
				userDtos.setErrorDescription(ErrorCodeDescription.ERROR_DUPLICATE_MOBILE_NO.getErrorDescription());
				return userDtos;
			}
			UserEntity user = ObjectConverter.userDtoToUser(userDto);
			user.setPassword(passwordEncoder.encode(userDto.getPassword()));
			Date currentDate = new Date();
			user.setCreatedDate(currentDate);

			UserEntity savedUser = userRepo.save(user);

			userDtos.setStatusCode(ErrorCodeDescription.STATUS_SIGNIN_SUCCESS.getErrorCode());
			userDtos.setErrorDescription(ErrorCodeDescription.STATUS_SIGNIN_SUCCESS.getErrorDescription());
			userDtos = ObjectConverter.userToUserDto(savedUser);
		} catch (Exception exception) {
			exception.printStackTrace();
			userDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			userDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> RegisterUser");
		return userDtos;
	}

	@Override
	public LoginResponseDto loginUser(UserDto userDto) {
		log.info("UserService Started ---> Login");
		LoginResponseDto loginResponseDto = new LoginResponseDto();
		try {
			UserEntity user = userRepo.findByMobile(userDto.getMobile());
			if (user != null) {
				if (passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
					String token = jwtUtil.generateToken(user.getMobile());
					loginResponseDto.setToken(token);
					loginResponseDto.setUserName(user.getName());
					loginResponseDto.setUserId(user.getId());
					loginResponseDto.setMessage("Login Success");
					loginResponseDto.setStatusCode(ErrorCodeDescription.STATUS_SIGNIN_SUCCESS.getErrorCode());
					loginResponseDto.setMessage(ErrorCodeDescription.STATUS_SIGNIN_SUCCESS.getErrorDescription());
				} else {
					loginResponseDto.setMessage("Login Failed");
					loginResponseDto.setStatusCode(ErrorCodeDescription.ERROR_WRONG_PASSWORD.getErrorCode());
					loginResponseDto
							.setErrorDescription(ErrorCodeDescription.ERROR_WRONG_PASSWORD.getErrorDescription());
				}
			} else {
				loginResponseDto.setMessage("Login Failed");
				loginResponseDto.setStatusCode(ErrorCodeDescription.ERROR_INVALID_USER.getErrorCode());
				loginResponseDto.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_USER.getErrorDescription());
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			loginResponseDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			loginResponseDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> Login");
		return loginResponseDto;
	}

	@Override
	public WrapperDto getAllUsers() {
		log.info("UserService Started ---> GetAllUsers");
		WrapperDto wrapperDto = new WrapperDto();
		try {
			List<UserEntity> userList = userRepo.findAll();
			if (userList == null || userList.isEmpty()) {
				log.warn("No users found in the database.");
				wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_INVALID_USER.getErrorCode());
				wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_USER.getErrorDescription());
				wrapperDto.setCount(userList.size());
				wrapperDto.setUserDtoList(new ArrayList<>());
				return wrapperDto;
			}
			List<UserDto> userDtoList = ObjectConverter.userListToUserDtoList(userList);
			wrapperDto.setCount(userDtoList.size());
			wrapperDto.setUserDtoList(userDtoList);
		} catch (Exception exception) {
			exception.printStackTrace();
			wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> GetAllUsers");
		return wrapperDto;
	}

	@Override
	public UserDto updateUser(UserDto userDto) {
		log.info("UserService Started ---> UpdateUser");
		UserDto userDtos = new UserDto();
		try {
			UserEntity existingUser = userRepo.findById(userDto.getId()).orElse(null);
			if (existingUser == null) {
				userDtos.setStatusCode(ErrorCodeDescription.ERROR_INVALID_USER.getErrorCode());
				userDtos.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_USER.getErrorDescription());
				return userDtos;
			}
			if (!existingUser.getMobile().equals(userDto.getMobile())) {
				UserEntity sameMobile = userRepo.findByMobile(userDto.getMobile());
				if (sameMobile != null) {
					userDtos.setStatusCode(ErrorCodeDescription.ERROR_DUPLICATE_MOBILE_NO.getErrorCode());
					userDtos.setErrorDescription(ErrorCodeDescription.ERROR_DUPLICATE_MOBILE_NO.getErrorDescription());
					return userDtos;
				}
			}
			existingUser = ObjectConverter.userDtoToUser(userDto);
			existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
			Date currentDate = new Date();
			existingUser.setCreatedDate(currentDate);

			UserEntity updatedUser = userRepo.save(existingUser);

			userDtos.setStatusCode(ErrorCodeDescription.STATUS_USER_UPDATED.getErrorCode());
			userDtos.setErrorDescription(ErrorCodeDescription.STATUS_USER_UPDATED.getErrorDescription());
			userDtos = ObjectConverter.userToUserDto(updatedUser);

		} catch (Exception exception) {
			exception.printStackTrace();
			userDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			userDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> UpdateUser");
		return userDtos;
	}

	public BaseDto deleteById(UserDto userDto) {
		log.info("UserService Started ---> deleteById");
		BaseDto baseDto = new BaseDto();
		try {
			Boolean exist = userRepo.existsById(userDto.getId());
			if (exist) {
				userRepo.deleteById(userDto.getId());
				baseDto.setStatusCode(ErrorCodeDescription.STATUS_USER_DELETED.getErrorCode());
				baseDto.setErrorDescription(ErrorCodeDescription.STATUS_USER_DELETED.getErrorDescription());
			} else {
				baseDto.setStatusCode(ErrorCodeDescription.ERROR_INVALID_USER.getErrorCode());
				baseDto.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_USER.getErrorDescription());
				log.warn("Attempted to delete non-existing user with ID {}.", userDto.getId());
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			baseDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			baseDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> deleteById");
		return baseDto;
	}

	public UserDto getUserById(UserDto userDto) {
		log.info("UserService Started ---> getuserById");
		UserDto userDtos = new UserDto();
		try {
			UserEntity user = userRepo.findById(userDto.getId()).orElse(null);
			if (user != null) {
				userDtos = ObjectConverter.userToUserDto(user);
			} else {
				userDtos.setStatusCode(ErrorCodeDescription.ERROR_INVALID_USER.getErrorCode());
				userDtos.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_USER.getErrorDescription());
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			userDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			userDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		log.info("UserService Ended ---> getuserById");
		return userDtos;
	}

}
