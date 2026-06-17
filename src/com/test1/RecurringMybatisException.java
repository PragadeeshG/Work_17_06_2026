package com.test1;

public class RecurringMybatisException {
	private String exceptionType;
	private String executingApp;
	private String invokedFor;
	private String allDsApplicable;
	private String dsName;
	private String dsScreenId;
	private String exceptionMedium;
	private Integer mailStatus;
	private String followUpRequired;
	private String mainEventType;
	private String entityState;

	public RecurringMybatisException() {

	}

	public RecurringMybatisException(String exceptionType, String executingApp, String invokedFor,
			String allDsApplicable, String dsName, String dsScreenId, String exceptionMedium, Integer mailStatus,
			String followUpRequired, String mainEventType, String entityState) {
		super();
		this.exceptionType = exceptionType;
		this.executingApp = executingApp;
		this.invokedFor = invokedFor;
		this.allDsApplicable = allDsApplicable;
		this.dsName = dsName;
		this.dsScreenId = dsScreenId;
		this.exceptionMedium = exceptionMedium;
		this.mailStatus = mailStatus;
		this.followUpRequired = followUpRequired;
		this.mainEventType = mainEventType;
		this.entityState = entityState;
	}

	public String getExceptionType() {
		return exceptionType;
	}

	public void setExceptionType(String exceptionType) {
		this.exceptionType = exceptionType;
	}

	public String getExecutingApp() {
		return executingApp;
	}

	public void setExecutingApp(String executingApp) {
		this.executingApp = executingApp;
	}

	public String getInvokedFor() {
		return invokedFor;
	}

	public void setInvokedFor(String invokedFor) {
		this.invokedFor = invokedFor;
	}

	public String getAllDsApplicable() {
		return allDsApplicable;
	}

	public void setAllDsApplicable(String allDsApplicable) {
		this.allDsApplicable = allDsApplicable;
	}

	public String getDsName() {
		return dsName;
	}

	public void setDsName(String dsName) {
		this.dsName = dsName;
	}

	public String getDsScreenId() {
		return dsScreenId;
	}

	public void setDsScreenId(String dsScreenId) {
		this.dsScreenId = dsScreenId;
	}

	public String getExceptionMedium() {
		return exceptionMedium;
	}

	public void setExceptionMedium(String exceptionMedium) {
		this.exceptionMedium = exceptionMedium;
	}

	public Integer getMailStatus() {
		return mailStatus;
	}

	public void setMailStatus(Integer mailStatus) {
		this.mailStatus = mailStatus;
	}

	public String getFollowUpRequired() {
		return followUpRequired;
	}

	public void setFollowUpRequired(String followUpRequired) {
		this.followUpRequired = followUpRequired;
	}

	public String getMainEventType() {
		return mainEventType;
	}

	public void setMainEventType(String mainEventType) {
		this.mainEventType = mainEventType;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
