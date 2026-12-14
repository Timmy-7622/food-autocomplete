package food_autocomplete;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import food_autocomplete.entity.Member;
import food_autocomplete.service.MemberService;

@ExtendWith(MockitoExtension.class)
public class MockitoBasicTest {

    @Mock
    private MemberService mockMemberService;
    private Member member;

    @BeforeEach
    void setUp() {
        member = new Member();
        member.setMemberId(100L);
    }

    @Test
    void testFindMember() {

        // // Arrange
        // MemberService mockMemberService = mock(MemberService.class);
        // Member member = new Member();
        // member.setMemberId(100L);

        when(mockMemberService.findByAccount("timmy003")).thenReturn(member);

        // Act
        Member result = mockMemberService.findByAccount("timmy003");

        // Assert
        assertNotNull(result);
        assertEquals(100L, result.getMemberId());

        verify(mockMemberService).findByAccount("timmy003");
    }

    @Test
    void testDifferentAccount() {
        lenient().when(mockMemberService.findByAccount("timmy003")).thenReturn(member);
        Member result = mockMemberService.findByAccount("admin");

        assertNull(result);
    }

    @Test
    void testAnyAccount() {
        when(mockMemberService.findByAccount(anyString())).thenReturn(member);
        Member result = mockMemberService.findByAccount("admin");

        assertNotNull(result);
        assertEquals(100L, result.getMemberId());
    }

    @Test
    void testVerifyTimes() {
        mockMemberService.findByAccount("timmy003");
        mockMemberService.findByAccount("timmy003");

        verify(mockMemberService, times(2)).findByAccount("timmy003");
        verify(mockMemberService, never()).findByAccount("admin");
    }

}
