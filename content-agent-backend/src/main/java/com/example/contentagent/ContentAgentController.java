package com.example.contentagent;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/agent")
public class ContentAgentController {
    private static final Set<String> SENSITIVE_WORDS = Set.of("违法", "违规", "敏感");

    @PostMapping("/generate")
    public Map<String, Object> generateContent(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        if (topic == null || topic.isEmpty()) {
            return Map.of("error", "主题不能为空");
        }
        List<String> contents = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            String content = String.format("%s - 推广文案示例 %d：这是关于“%s”的高质量内容，简洁、吸引人。",
                    new Date(), i, topic);
            for (String word : SENSITIVE_WORDS) {
                if (content.contains(word)) {
                    content = content.replace(word, "***");
                }
            }
            contents.add(content);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("topic", topic);
        result.put("contents", contents);
        result.put("count", contents.size());
        return result;
    }
}