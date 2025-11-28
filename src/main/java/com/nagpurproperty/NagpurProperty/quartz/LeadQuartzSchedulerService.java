
package com.nagpurproperty.NagpurProperty.quartz;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
import org.quartz.*;
import org.quartz.impl.matchers.GroupMatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Set;


//It contains logic to schedule Quartz jobs (i.e., background tasks that run at scheduled times).

@Service
public class LeadQuartzSchedulerService {

    @Autowired
    private Scheduler scheduler;

    private Logger logger = LoggerFactory.getLogger(LeadQuartzSchedulerService.class);

    private static final ZoneId IST_ZONE = ZoneId.of("Asia/Kolkata");

    public void scheduleFollowUpJob(Long leadId, String leadName,
                                    Long ownerId, String ownerType,
                                    ZonedDateTime nextFollowUp,
                                    FollowUpType followUpType,Long leadLogId,String projectName)throws SchedulerException {

//        // Convert LocalDateTime to ZonedDateTime in IST
//        ZonedDateTime nextFollowUpZoned = nextFollowUp.atZone(IST_ZONE);

        // 30 minutes before follow-up
        ZonedDateTime triggerTimeZoned = nextFollowUp.minusMinutes(30);

        // Convert to java.util.Date for Quartz
        Date startTime = Date.from(triggerTimeZoned.toInstant());


        logger.info("LeadLogId is : "+leadLogId);
        logger.info("ownerId is : "+ownerId);
        logger.info("owner type : "+ownerType);
        logger.info("Next FollowUp (IST): {}", nextFollowUp
                .format(DateTimeFormatter.ofPattern("dd MMM yyyy 'at' hh:mm a")));
        logger.info("follow up type : "+followUpType);

        // This tells Quartz what job to run, and with what parameter
        // withIdentity created unique job name
        // adds parameters that your job can access

        //Shedular not store the job instance so, here we use JobDetails the job details is store the job instance.
        JobDetail jobDetail = JobBuilder.newJob(LeadFollowUpNotificationJob.class)
                .withIdentity("followUpJob_" + leadId+ "notification_time_"+startTime, "leadReminders")
                .usingJobData("leadId", leadId)
                .usingJobData("leadName", leadName)
                .usingJobData("ownerId", ownerId)
                .usingJobData("ownerType", ownerType.trim().toUpperCase())
                .usingJobData("followUpType", followUpType.toString())
                .usingJobData("followUpTime", nextFollowUp.format(DateTimeFormatter.ofPattern("dd MMM yyyy 'at' hh:mm a")))
                .usingJobData("leadLogId",leadLogId)
                .usingJobData("projectName",projectName)
                .build();

        // trigger tells quartz when to run the jobs
        // start() ->  the time when we run
        // SimpleScheduleBuilder.simpleSchedule() is used for one-time jobs (not recurring)

        // trigger is mechanism is used to scheduled the task.Trigger instance fires the execution job.
        // when trigger fires it's invoke the job instance method that is execute and execute we define the task which need to perform.
        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("followUpTrigger_" + leadId+"notification_time_"+startTime, "leadReminders")
                .startAt(startTime)
                .withSchedule(SimpleScheduleBuilder.simpleSchedule())
                .build();

        //This tells Quartz to schedule the job with the JobDetail and Trigger defined above
        scheduler.scheduleJob(jobDetail, trigger);

        logger.info("notification shedule correctly.");
    }


    public void deleteFollowUpJob(Long leadId) throws SchedulerException{

        //Get all JobKeys using group name
        // here 'leadReminders' is group name which we specified at time of job shedular
        Set<JobKey> jobKeys = scheduler.getJobKeys(GroupMatcher.jobGroupEquals("leadReminders"));

        // loop through jobs, load their JobDataMap, and check for leadId value
        for (JobKey jobKey : jobKeys){
            JobDetail jobDetail = scheduler.getJobDetail(jobKey);
            if (jobDetail.getJobDataMap().getLong("leadId")==leadId){
                scheduler.deleteJob(jobKey);
            }
        }
    }

    public void deleteFollowUpJob(Long leadId, Long leadLogId) throws SchedulerException {
        Set<JobKey> jobKeys = scheduler.getJobKeys(GroupMatcher.jobGroupEquals("leadReminders"));

        // loop through jobs, load their JobDataMap, and check for leadId value
        for (JobKey jobKey : jobKeys){
            JobDetail jobDetail = scheduler.getJobDetail(jobKey);
            if (jobDetail.getJobDataMap().getLong("leadId")==leadId && jobDetail.getJobDataMap().getLong("leadLogId")==leadLogId){
                scheduler.deleteJob(jobKey);
            }
        }

    }

    public void updateFollowUpJob(Long leadId, String leadName,
                                  Long ownerId, String ownerType,
                                  ZonedDateTime nextFollowUp,
                                  FollowUpType followUpType,Long leadLogId,String projectName) throws SchedulerException{

        deleteFollowUpJob(leadId,leadLogId);

        // Reschedule with updated info
        scheduleFollowUpJob(leadId, leadName, ownerId, ownerType, nextFollowUp, followUpType, leadLogId,projectName);

    }
}