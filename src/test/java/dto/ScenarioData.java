package dto;

public class ScenarioData {
    private final String scenarioId;
    private final String senderId;
    private final String receiverId;
    private final String yyId;
    private final String mId;
    private final String dSL1;
    private final String expectedStatusCode;
    private final String testCaseStatus;
    //
    //

    private ScenarioData(Builder builder) {
        this.scenarioId = builder.scenarioId;
        this.senderId = builder.senderId;
        this.receiverId = builder.receiverId;
        this.yyId = builder.yyId;
        this.mId = builder.mId;
        this.dSL1 = builder.dSL1;
        this.expectedStatusCode = builder.expectedStatusCode;
        this.testCaseStatus = builder.testCaseStatus;

    }

    public String getScenarioId() {
        return scenarioId;
    }

    public String getyyId() {
        return yyId;
    }

    public String getMemberId() {
        return mId;
    }

    public static class Builder {
        private String scenarioId;
        private String senderId;
        private String receiverId;
        private String yyId;
        private String mId;
        private String dSL1;
        private String expectedStatusCode;
        private String testCaseStatus;
        //
        //

        public Builder setScenarioId(String scenarioId) {
            this.scenarioId = scenarioId;
            return this;
        }

        public Builder setSenderId(String senderId) {
            this.senderId = senderId;
            return this;
        }

        public Builder setReceiverId(String receiverId) {
            this.receiverId = receiverId;
            return this;
        }

        public Builder setyyId(String yyId) {
            this.yyId = yyId;
            return this;
        }

        public Builder setMemberId(String memberId) {
            this.mId = memberId;
            return this;
        }

        public Builder setDosServiceLine1(String dosServiceLine1) {
            this.dSL1 = dosServiceLine1;
            return this;
        }

        public Builder setExpectedStatusCode(String expectedStatusCode) {
            this.expectedStatusCode = expectedStatusCode;
            return this;
        }

        public Builder setTestCaseStatus(String testCaseStatus) {
            this.testCaseStatus = testCaseStatus;
            return this;
        }

        public ScenarioData build() {
            return new ScenarioData(this);
        }

        @Override
        public String toString() {
            return "Builder{" +
                    "scenarioId='" + scenarioId + '\'' +
                    ", senderId='" + senderId + '\'' +
                    ", receiverId='" + receiverId + '\'' +
                    ", yyId='" + yyId + '\'' +
                    ", memberId='" + mId + '\'' +
                    ", dosServiceLine1='" + dSL1 + '\'' +
                    ", expectedStatusCode='" + expectedStatusCode + '\'' +
                    ", testCaseStatus='" + testCaseStatus + '\'' +
                    '}';
        }
    }
}
