package com.project.settlement.processor_service.config.exception;

public class KafkaException {
    public static class RetryableProcessingException extends RuntimeException {
        public RetryableProcessingException(String msg) {
            super(msg);
        }
    }

    public static class NonRetryableProcessingException extends RuntimeException {
        public NonRetryableProcessingException(String msg) {
            super(msg);
        }
    }
}
