package com.eighttree.bklogs.openAi.eum;

/**
 * ChatGPTRoleEum 类
 *
 * @author Eighttree
 * @since 2023/3/13 11:47
 */
public enum ChatGPTRoleEum {
    /**
     * system
     */
    SYSTEM("system"),
    /**
     * user
     */
    USER("user"),
    /**
     * assistant
     */
    ASSISTANT("assistant");
    private final String role;

    ChatGPTRoleEum(String role) {
        this.role = role;
    }

    public String getRole() {
        return this.role;
    }
}
