package com.example.mcpserver.model;

import java.util.List;

public record ComplianceCheckResult(String standard, String topic,
                                    boolean compliant, List<String> missingDisclosures,
                                    String summary) {
}
