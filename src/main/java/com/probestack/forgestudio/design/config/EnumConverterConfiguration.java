package com.probestack.forgestudio.design.config;

import com.probestack.forgestudio.design.model.PaymentIntentStatus;
import com.probestack.forgestudio.design.model.PaymentMethodType;
import com.probestack.forgestudio.design.model.PaymentStatus;
import com.probestack.forgestudio.design.model.WebhookEventType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;

@Configuration
public class EnumConverterConfiguration {

    @Bean(name = "com.probestack.forgestudio.design.config.EnumConverterConfiguration.paymentIntentStatusConverter")
    Converter<String, PaymentIntentStatus> paymentIntentStatusConverter() {
        return new Converter<String, PaymentIntentStatus>() {
            @Override
            public PaymentIntentStatus convert(String source) {
                return PaymentIntentStatus.fromValue(source);
            }
        };
    }
    @Bean(name = "com.probestack.forgestudio.design.config.EnumConverterConfiguration.paymentMethodTypeConverter")
    Converter<String, PaymentMethodType> paymentMethodTypeConverter() {
        return new Converter<String, PaymentMethodType>() {
            @Override
            public PaymentMethodType convert(String source) {
                return PaymentMethodType.fromValue(source);
            }
        };
    }
    @Bean(name = "com.probestack.forgestudio.design.config.EnumConverterConfiguration.paymentStatusConverter")
    Converter<String, PaymentStatus> paymentStatusConverter() {
        return new Converter<String, PaymentStatus>() {
            @Override
            public PaymentStatus convert(String source) {
                return PaymentStatus.fromValue(source);
            }
        };
    }
    @Bean(name = "com.probestack.forgestudio.design.config.EnumConverterConfiguration.webhookEventTypeConverter")
    Converter<String, WebhookEventType> webhookEventTypeConverter() {
        return new Converter<String, WebhookEventType>() {
            @Override
            public WebhookEventType convert(String source) {
                return WebhookEventType.fromValue(source);
            }
        };
    }

}
