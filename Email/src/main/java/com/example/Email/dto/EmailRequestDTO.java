package com.example.Email.dto;
public class EmailRequestDTO {

    private String to;
    private String subject;
    private String message;
    private String cc;
    private String bcc;
    private boolean html;
    private String plainTextAttachment;
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getBcc() {
		return bcc;
	}
	public void setBcc(String bcc) {
		this.bcc = bcc;
	}
	public boolean isHtml() {
		return html;
	}
	public void setHtml(boolean html) {
		this.html = html;
	}
    public String getPlainTextAttachment() { return plainTextAttachment; }
    public void setPlainTextAttachment(String plainTextAttachment) {
        this.plainTextAttachment = plainTextAttachment;
    }
    // getters & setters
}