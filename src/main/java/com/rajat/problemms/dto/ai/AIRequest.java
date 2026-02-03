package com.rajat.problemms.dto.ai;

public record AIRequest(
        String systemPrompt,
        String userPrompt,
        byte[] image
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String systemPrompt;
        private String userPrompt;
        private byte[] image;

        public Builder system(String value) {
            this.systemPrompt = value;
            return this;
        }

        public Builder user(String value) {
            this.userPrompt = value;
            return this;
        }

        public Builder image(byte[] value) {
            this.image = value;
            return this;
        }

        public AIRequest build() {
            return new AIRequest(systemPrompt, userPrompt, image);
        }
    }
}
