package com.taxbridge.qmessenger.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "templates", schema = "qm")
public class Template {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "template_id")
    private Integer templateId;
    @Column(name = "template_subject")
    private String templateSubject;
    @Column(name = "template_body", columnDefinition = "text")
    private String templateBody;
    @Column(name = "template_type_code")
    private Short templateTypeCode;
    public Integer getTemplateId() { return templateId; }
    public void setTemplateId(Integer templateId) { this.templateId = templateId; }
    public String getTemplateSubject() { return templateSubject; }
    public void setTemplateSubject(String templateSubject) { this.templateSubject = templateSubject; }
    public String getTemplateBody() { return templateBody; }
    public void setTemplateBody(String templateBody) { this.templateBody = templateBody; }
    public Short getTemplateTypeCode() { return templateTypeCode; }
    public void setTemplateTypeCode(Short templateTypeCode) { this.templateTypeCode = templateTypeCode; }
}
