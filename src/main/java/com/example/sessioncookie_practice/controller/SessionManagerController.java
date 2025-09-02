package com.example.sessioncookie_practice.controller;


import com.example.sessioncookie_practice.model.User;
import com.example.sessioncookie_practice.session.SessionManager;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/session")
public class SessionManagerController {

    private final SessionManager sessionManager = new SessionManager();

    // 임시 사용자 (DB 대신 사용)
    private final User dummyUser = new User("jeonghun", "1234");

    // 로그인
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpServletResponse response) {
        if (!dummyUser.getUsername().equals(username) ||
                !dummyUser.getPassword().equals(password)) {
            return "로그인 실패: 아이디 또는 비밀번호가 틀립니다.";
        }

        sessionManager.createSession(username, response);
        return "로그인 성공!";
    }

    // 마이페이지
    @GetMapping("/mypage")
    public String myPage(HttpServletRequest request) {
        Object session = sessionManager.getSession(request);
        if (session == null) {
            return "로그인이 필요합니다.";
        }
        return "마이페이지 - 사용자: " + session;
    }

    // 로그아웃
    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        sessionManager.expire(request);
        return "로그아웃 완료";
    }
}

