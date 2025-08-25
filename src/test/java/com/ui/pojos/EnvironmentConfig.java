package com.ui.pojos;

public class EnvironmentConfig {
	    private String env;
	    private EnvDetails qa;
	    private EnvDetails dev;
	    private EnvDetails prod;
		public String getEnv() {
			return env;
		}
		public void setEnv(String env) {
			this.env = env;
		}
		public EnvDetails getQa() {
			return qa;
		}
		public void setQa(EnvDetails qa) {
			this.qa = qa;
		}
		public EnvDetails getDev() {
			return dev;
		}
		public void setDev(EnvDetails dev) {
			this.dev = dev;
		}
		public EnvDetails getProd() {
			return prod;
		}
		public void setProd(EnvDetails prod) {
			this.prod = prod;
		}
	    
		 public EnvDetails getActiveEnvDetails() {
			
		        switch(env.toUpperCase()) {
		            case "qa":
		                return qa;
		            case "dev":
		                return dev;
		            case "prod":
		                return prod;
		            default:
		                throw new IllegalArgumentException("Invalid environment: " );
		        }
		    }

}
