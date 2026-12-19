package com.proj.service;

import com.proj.enums.State;
import com.proj.model.user;
import com.proj.repository.UserRepository;
import com.proj.request.UserRequest;
import com.proj.util.tokenGenerator;

import java.util.HashMap;
import java.util.StringJoiner;

public class UserService {

    private static final String NAME_REGEX = "[A-Z][a-z0-9]*";

    private static final String SURNAME_REGEX = "[A-Z][a-zA-Z0-9 -]*";

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$";


    private HashMap<String, String> errorMessages = new HashMap<>();

    public void saveUser(UserRequest userRequest) {
        validatesFields(userRequest);
        user user = toUser(userRequest);
        UserRepository.save(user);

    }

    private void validatesFields(UserRequest userRequest) {

        StringJoiner stringJoiner = new StringJoiner("\n");

        if (userRequest.getName() == null ||
                !userRequest.getName().matches(NAME_REGEX)) {
            stringJoiner.add("Name must contain alphanumeric characters");
        }

        if (userRequest.getSurname() == null ||
                !userRequest.getSurname().matches(SURNAME_REGEX)) {
            stringJoiner.add("Surname must contain alphanumeric characters");
        }

        if (userRequest.getEmail() == null ||
                !userRequest.getEmail().matches(EMAIL_REGEX)) {
            stringJoiner.add( "Invalid email format");

        }

        // Year must be between 1920-2026
        if (!validateYear(userRequest.getYear())){
            stringJoiner.add("invalid year, must be between 1920-2026");
        }

        if (!checkPassword(userRequest.getPassword())) {
            stringJoiner.add("Invalid password must contain a least 8 characters, 2 digits and 1 uppercase");

        }
        if (errorMessages.get("email") != null && !validateDuplication(userRequest.getEmail())){
            stringJoiner.add("User already exists with given email");
        }
        if (stringJoiner.length() > 0){
            throw new RuntimeException(stringJoiner.toString());
        }
    }

    private boolean validateYear(int year) {
        return year >= 1920 && year <= 2026;
    }

    public boolean checkPassword(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        int numberOfDigits = 0;
        int numberOfUppercase = 0;

        for (int i = 0; i < password.length(); i++) {

            if (Character.isDigit(password.charAt(i))) {
                numberOfDigits++;
            }

            if (Character.isUpperCase(password.charAt(i))) {
                numberOfUppercase++;
            }
        }

        return numberOfDigits >= 2 && numberOfUppercase >= 1;
    }

    private boolean validateDuplication(String email) {
        user user = UserRepository.getUserByEmail(email);
        return user == null;
    }

    private user toUser(UserRequest userRequest){

        String verifyCode = tokenGenerator.genereteVerifyCode();

        user user = new user();
        user.setId(0);
        user.setName(userRequest.getName());
        user.setSurname(userRequest.getSurname());
        user.setYear(userRequest.getYear());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setState(State.INACTIVE);
        user.setVerificationCode(verifyCode);
        user.setResetToken(null);

        return user;
    }
}
