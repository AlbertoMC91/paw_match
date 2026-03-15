package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.MatchInboxDTO;
import apirest.pawmatch.modelo.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/inbox")
    public List<MatchInboxDTO> inbox() {
        return chatService.inbox();
    }
}