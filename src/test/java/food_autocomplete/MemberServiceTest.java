package food_autocomplete;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import food_autocomplete.dto.MemberUpdateDTO;
import food_autocomplete.entity.Member;
import food_autocomplete.exception.DuplicateEmailException;
import food_autocomplete.exception.MemberAlreadyExistsException;
import food_autocomplete.repository.MemberRepository;
import food_autocomplete.service.MemberService;
import jakarta.validation.constraints.Email;

@ExtendWith(MockitoExtension.class)
public class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private MemberService memberService;

    @Test
    void testRegisterSuccess() {
        Member member = new Member();

        member.setAccount("timmy003");
        member.setPassword("123456");
        member.setName("Timmy");
        member.setEmail("timmy@example.com");
        member.setPhone("0973123456");

        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.empty());
        when(memberRepository.existsByEmail("timmy@example.com")).thenReturn(false);
        when(passwordEncoder.encode("123456")).thenReturn("encodedPassword");
        when(memberRepository.save(any(Member.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Member result = memberService.register(member);

        assertNotNull(result);
        assertEquals("timmy003", result.getAccount());
        assertEquals("encodedPassword", result.getPassword());
        assertEquals("MEMBER", result.getRole());

        verify(passwordEncoder).encode("123456");
        verify(memberRepository).save(member);
    }

    @Test
    void testRegisterDuplicateAccount() {

        // Arrange
        Member member = new Member();
        member.setAccount("timmy003");

        Member existingMember = new Member();
        existingMember.setAccount("timmy003");

        when(memberRepository.findByAccount("timmy003"))
                .thenReturn(Optional.of(existingMember));

        // Act & Assert
        MemberAlreadyExistsException exception = assertThrows(
                MemberAlreadyExistsException.class,
                () -> memberService.register(member));

        assertEquals("帳號已存在", exception.getMessage());

        verify(memberRepository).findByAccount("timmy003");

        verify(memberRepository, never()).save(any(Member.class));

        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void testRegisterDuplicateEmail() {
        Member member = new Member();
        member.setAccount("timmy003");
        member.setEmail("timmy@example.com");
        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.empty());
        when(memberRepository.existsByEmail("timmy@example.com")).thenReturn(true);

        DuplicateEmailException exception = assertThrows(DuplicateEmailException.class,
                () -> memberService.register(member));
        assertEquals("此 Email 已被註冊，請使用其他 Email", exception.getMessage());
        verify(memberRepository).findByAccount("timmy003");
        verify(memberRepository).existsByEmail("timmy@example.com");
        verify(memberRepository, never()).save(any(Member.class));
        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void testLoginSuccess() {
        Member member = new Member();
        member.setAccount("timmy004");
        member.setPassword("encodedPassword");
        when(memberRepository.findByAccount("timmy004")).thenReturn(Optional.of(member));
        when(passwordEncoder.matches("sss321123", "encodedPassword")).thenReturn(true);

        Member result = memberService.login("timmy004", "sss321123");
        assertEquals("timmy004", result.getAccount());
        verify(memberRepository).findByAccount("timmy004");
        verify(passwordEncoder).matches("sss321123", "encodedPassword");
    }

    @Test
    void testLoginAccountNotFound() {
        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> memberService.login("timmy003", "123456"));

        assertEquals("帳號不存在", exception.getMessage());
        verify(memberRepository).findByAccount("timmy003");
        verify(passwordEncoder, never()).matches(anyString(), anyString());
    }

    @Test
    void testLoginWrongPassword() {
        Member member = new Member();
        member.setAccount("timmy003");
        member.setPassword("encodedPassword");

        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.of(member));
        when(passwordEncoder.matches("999999", "encodedPassword")).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> memberService.login("timmy003", "999999"));
        assertEquals("密碼錯誤", exception.getMessage());
        verify(memberRepository).findByAccount("timmy003");
        verify(passwordEncoder).matches("999999", "encodedPassword");
    }

    @Test
    void testFindByAccount() {
        Member member = new Member();
        member.setAccount("timmy003");
        member.setMemberId(100L);
        member.setName("Yimmy");

        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.of(member));
        Member result = memberService.findByAccount("timmy003");
        assertEquals(100L, result.getMemberId());
        assertEquals("timmy003", result.getAccount());
        assertEquals("Yimmy", result.getName());

        verify(memberRepository).findByAccount("timmy003");
    }

    @Test
    void testUpdateMemberSuccess() {

        Member member = new Member();
        member.setMemberId(100L);
        member.setAccount("timmy003");
        member.setName("Timmy");
        member.setEmail("old@example.com");
        member.setPhone("0911111111");

        // 前端送來的資料
        MemberUpdateDTO dto = new MemberUpdateDTO();
        dto.setName("Timmy Chen");
        dto.setEmail("new@example.com");
        dto.setPhone("0973150508");

        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.of(member));
        when(memberRepository.existsByEmailAndMemberIdNot("new@example.com", 100L)).thenReturn(false);
        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        Member result = memberService.updateMember("timmy003", dto);

        assertNotNull(result);
        assertEquals(100L, result.getMemberId());
        assertEquals("Timmy Chen", result.getName());
        assertEquals("new@example.com", result.getEmail());
        assertEquals("0973150508", result.getPhone());
        verify(memberRepository).findByAccount("timmy003");

        verify(memberRepository)
                .existsByEmailAndMemberIdNot("new@example.com", 100L);

        verify(memberRepository).save(member);
    }

    @Test
    void testUpdateDuplicateEmail() {
        Member member = new Member();
        member.setMemberId(100L);
        member.setAccount("timmy003");
        member.setEmail("old@example.com");

        MemberUpdateDTO dto = new MemberUpdateDTO();
        dto.setEmail("new@example.com");
        when(memberRepository.findByAccount("timmy003")).thenReturn(Optional.of(member));
        when(memberRepository.existsByEmailAndMemberIdNot("new@example.com", 100L)).thenReturn(true);
        DuplicateEmailException exception = assertThrows(DuplicateEmailException.class,
                () -> memberService.updateMember("timmy003", dto));
        assertEquals("此 Email 已被註冊，請使用其他 Email",
                exception.getMessage());
        verify(memberRepository).findByAccount("timmy003");
        verify(memberRepository)
                .existsByEmailAndMemberIdNot("new@example.com", 100L);
        verify(memberRepository, never()).save(any(Member.class));
    }
}