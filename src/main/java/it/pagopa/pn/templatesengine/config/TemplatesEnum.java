package it.pagopa.pn.templatesengine.config;

import lombok.Getter;

@Getter
public enum TemplatesEnum {

    ANALOG_DELIVERY_WORKFLOW_FAILURE_LEGAL_FACT("analogDeliveryWorkflowFailureLegalFact"),
    ANALOG_DELIVERY_WORKFLOW_TIMEOUT_LEGAL_FACT("analogDeliveryWorkflowTimeoutLegalFact"),
    MALFUNCTION_LEGAL_FACT("malfunctionLegalFact"),
    NOTIFICATION_RECEIVED_LEGAL_FACT("notificationReceivedLegalFact"),
    NOTIFICATION_VIEWED_LEGAL_FACT("notificationViewedLegalFact"),
    NOTIFICATION_CANCELLED_LEGAL_FACT("notificationCancelledLegalFact"),
    NOTIFICATION_AAR("notificationAar"),
    NOTIFICATION_AAR_RADDALT("notificationAarRaddAlt"),
    NOTIFICATION_AAR_FOR_SUBJECT("notificationAarForSubject"),
    NOTIFICATION_AAR_FOR_EMAIL_ANALOG("notificationAarForEmailAnalog"),
    NOTIFICATION_AAR_FOR_EMAIL_DIGITAL("notificationAarForEmailDigital"),
    NOTIFICATION_AAR_FOR_PEC("notificationAarForPec"),
    NOTIFICATION_AAR_FOR_SMS_ANALOG("notificationAarForSmsAnalog"),
    NOTIFICATION_AAR_FOR_SMS_DIGITAL("notificationAarForSmsDigital"),
    NOTIFICATION_AAR_FOR_WHATSAPP_ANALOG("notificationAarForWhatsappAnalog"),
    NOTIFICATION_AAR_FOR_WHATSAPP_DIGITAL("notificationAarForWhatsappDigital"),
    MAIL_VERIFICATION_CODE_BODY("mailVerificationCodeBody"),
    MAIL_VERIFICATION_CODE_SUBJECT("mailVerificationCodeSubject"),
    PEC_DELIVERY_WORKFLOW_LEGAL_FACT("pecDeliveryWorkflowLegalFact"),
    SMS_VERIFICATION_CODE_BODY("smsVerificationCodeBody"),
    WHATSAPP_VERIFICATION_CODE_BODY("whatsappVerificationCodeBody"),
    PEC_VERIFICATION_CODE_BODY("pecVerificationCodeBody"),
    PEC_VERIFICATION_CODE_SUBJECT("pecVerificationCodeSubject"),
    PEC_VALIDATION_CONTACTS_REJECT_BODY("pecValidationContactsRejectBody"),
    PEC_VALIDATION_CONTACTS_REJECT_SUBJECT("pecValidationContactsRejectSubject"),
    PEC_VALIDATION_CONTACTS_SUCCESS_BODY("pecValidationContactsSuccessBody"),
    PEC_VALIDATION_CONTACTS_SUCCESS_SUBJECT("pecValidationContactsSuccessSubject"),
    NOTIFICATION_CCE_FOR_EMAIL("notificationCceForEmail"),
    NOTIFICATION_CCE_FOR_SUBJECT("notificationCceForSubject"),
    ANALOG_FEEDBACK_AVAILABILITY_STATEMENT("analogFeedbackAvailabilityStatement"),
    INFORMAL_ANALOG_COMMUNICATION("informalAnalogCommunication"),
    INFORMAL_EMAIL_COMMUNICATION_BODY("informalEmailCommunicationBody"),
    INFORMAL_EMAIL_COMMUNICATION_SUBJECT("informalEmailCommunicationSubject"),
    INFORMAL_IO_COMMUNICATION("informalIoCommunication"),
    INFORMAL_PEC_COMMUNICATION_BODY("informalPecCommunicationBody"),
    INFORMAL_PEC_COMMUNICATION_SUBJECT("informalPecCommunicationSubject"),
    INFORMAL_SMS_COMMUNICATION("informalSmsCommunication"),
    INFORMAL_COURTESY_SMS_COMMUNICATION("informalCourtesySmsCommunication"),
    INFORMAL_COURTESY_EMAIL_COMMUNICATION_BODY("informalCourtesyEmailCommunicationBody"),
    INFORMAL_COURTESY_EMAIL_COMMUNICATION_SUBJECT("informalCourtesyEmailCommunicationSubject"),
    INDEX_FACSIMILE("indexFacsimile");


    private final String template;

    TemplatesEnum(String template) {
        this.template = template;
    }
}