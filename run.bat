mkdir bin
javac -d bin -cp .;lib\sqlite-jdbc-3.40.0.0.jar src\com\liuzeyu\jobtracker\model\Job.java src\com\liuzeyu\jobtracker\util\DBUtil.java src\com\liuzeyu\jobtracker\dao\JobDAO.java src\com\liuzeyu\jobtracker\controller\JobController.java src\com\liuzeyu\jobtracker\view\JobView.java src\com\liuzeyu\jobtracker\JobTrackerApp.java
java -cp .;lib\sqlite-jdbc-3.40.0.0.jar;bin com.liuzeyu.jobtracker.JobTrackerApp
pause