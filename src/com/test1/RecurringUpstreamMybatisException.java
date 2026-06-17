package com.test1;

public class RecurringUpstreamMybatisException {
	private String exceptionType;
	private String sourceApplication;
	private boolean subStatus;
	private Integer appCode;
	private String parentType;
	private String debugMode;
	private Integer offlineMode;
	private String fixVersion;
	private String affectVersion;
	private Integer maxVersion;
	private String mailTo;
	private String mailCc;
	private String mailBcc;

	public RecurringUpstreamMybatisException() {

	}

	public RecurringUpstreamMybatisException(String exceptionType, String sourceApplication, boolean subStatus,
			Integer appCode, String parentType, String debugMode, Integer offlineMode, String fixVersion,
			String affectVersion, Integer maxVersion, String mailTo, String mailCc, String mailBcc) {
		super();
		this.exceptionType = exceptionType;
		this.sourceApplication = sourceApplication;
		this.subStatus = subStatus;
		this.appCode = appCode;
		this.parentType = parentType;
		this.debugMode = debugMode;
		this.offlineMode = offlineMode;
		this.fixVersion = fixVersion;
		this.affectVersion = affectVersion;
		this.maxVersion = maxVersion;
		this.mailTo = mailTo;
		this.mailCc = mailCc;
		this.mailBcc = mailBcc;
	}

	public String getExceptionType() {
		return exceptionType;
	}

	public void setExceptionType(String exceptionType) {
		this.exceptionType = exceptionType;
	}

	public String getSourceApplication() {
		return sourceApplication;
	}

	public void setSourceApplication(String sourceApplication) {
		this.sourceApplication = sourceApplication;
	}

	public boolean isSubStatus() {
		return subStatus;
	}

	public void setSubStatus(boolean subStatus) {
		this.subStatus = subStatus;
	}

	public Integer getAppCode() {
		return appCode;
	}

	public void setAppCode(Integer appCode) {
		this.appCode = appCode;
	}

	public String getParentType() {
		return parentType;
	}

	public void setParentType(String parentType) {
		this.parentType = parentType;
	}

	public String getDebugMode() {
		return debugMode;
	}

	public void setDebugMode(String debugMode) {
		this.debugMode = debugMode;
	}

	public Integer getOfflineMode() {
		return offlineMode;
	}

	public void setOfflineMode(Integer offlineMode) {
		this.offlineMode = offlineMode;
	}

	public String getFixVersion() {
		return fixVersion;
	}

	public void setFixVersion(String fixVersion) {
		this.fixVersion = fixVersion;
	}

	public String getAffectVersion() {
		return affectVersion;
	}

	public void setAffectVersion(String affectVersion) {
		this.affectVersion = affectVersion;
	}

	public Integer getMaxVersion() {
		return maxVersion;
	}

	public void setMaxVersion(Integer maxVersion) {
		this.maxVersion = maxVersion;
	}

	public String getMailTo() {
		return mailTo;
	}

	public void setMailTo(String mailTo) {
		this.mailTo = mailTo;
	}

	public String getMailCc() {
		return mailCc;
	}

	public void setMailCc(String mailCc) {
		this.mailCc = mailCc;
	}

	public String getMailBcc() {
		return mailBcc;
	}

	public void setMailBcc(String mailBcc) {
		this.mailBcc = mailBcc;
	}

}
