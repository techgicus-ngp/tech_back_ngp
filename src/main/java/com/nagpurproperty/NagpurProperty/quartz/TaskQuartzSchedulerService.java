package com.nagpurproperty.NagpurProperty.quartz;


import org.quartz.*;
import org.quartz.impl.matchers.GroupMatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.Set;

@Service
public class TaskQuartzSchedulerService {

    @Autowired
    private Scheduler scheduler;

    private static final Logger logger = LoggerFactory.getLogger(TaskQuartzSchedulerService.class);

    public void scheduleTaskDeadline(Long taskId, String taskName,
                                     String assignedName,
                                     LocalDate dueDate, LocalTime dueTime, Long taskCreatorId,
                                     String taskCreatorType,Long assignedId,
                                     String assignedType) throws SchedulerException {

        logger.info("Inside the task sheduler");

        // notification time of  assigner to notify the deadline
        Date notificationTime = Timestamp.valueOf(dueDate.atTime(dueTime));

        logger.info("Due time is : "+dueTime);

        JobDetail jobDetail = JobBuilder.newJob(TaskDeadlineJob.class)
                .withIdentity("taskJob_"+taskId+"_assignedId_"+assignedId+"_assignedType_"+assignedType,"task-deadlinesReminder")
                .usingJobData("taskId",taskId)
                .usingJobData("taskName",taskName)
                .usingJobData("assignedName",assignedName)
                .usingJobData("assignedId",assignedId)
                .usingJobData("assignedType",assignedType)
                .usingJobData("taskCreatorId",taskCreatorId)
                .usingJobData("taskCreatorType",taskCreatorType)
                .usingJobData("dueDate",dueDate.toString())
                .usingJobData("duetime",dueTime.toString())
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("taskJob_"+taskId+"_assignedId_"+assignedId+"_assignedType_"+assignedType,"task-deadlinesReminder")
                .startAt(notificationTime)
                .withSchedule(SimpleScheduleBuilder.simpleSchedule())
                .build();

        scheduler.scheduleJob(jobDetail,trigger);

        logger.info("task schduled correctly.");
    }


    public void deleteTaskDeadlineOfEmployee(Long taskId,Long assignedId,String assignedType) throws SchedulerException{

        logger.info("Inside the delete the task deadline method");
        logger.info("taskId : "+taskId);
        logger.info("assignedId : "+assignedId);
        logger.info("assignedType : "+assignedType);

        // ✅ Use the same keys as scheduleTaskDeadline
        JobKey jobKey = JobKey.jobKey("taskJob_"+taskId+"_assignedId_"+assignedId+"_assignedType_"+assignedType,"task-deadlinesReminder");

        scheduler.deleteJob(jobKey);


//        Set<JobKey> jobKeys = scheduler.getJobKeys(GroupMatcher.jobGroupEquals("taskDeadlineReminder"));
//
//        // loop through jobs, load their JobDataMap, and check for leadId value
//        for (JobKey jobKey : jobKeys){
//            JobDetail jobDetail = scheduler.getJobDetail(jobKey);
//
//            logger.info("Job key is : "+jobKey.toString());
//
//            if (jobDetail.getJobDataMap().getLong("taskId")==taskId &&
//            jobDetail.getJobDataMap().getString("assignedName").equals(assignedName) &&
//            jobDetail.getJobDataMap().getLong("assignedId")==assignedId
//            && jobDetail.getJobDataMap().getString("assignedType").equals(assignedType)){
//                logger.info("condition is match");
//                scheduler.deleteJob(jobKey);
//
//                logger.info("Task deadline delete succefully.");
//            }
//        }
    }

    public void updateTaskDeadline(Long taskId, String taskName,
                                   String assignedName,
                                   LocalDate newDueDate, LocalTime newDueTime, Long taskCreatorId,
                                   String taskCreatorType,Long assignedId,
                                   String assignedType) throws SchedulerException {

        logger.info("Inside the update task deline method");
        logger.info("taskId : "+taskId);
        logger.info("assignedId : "+assignedId);
        logger.info("assignedType : "+assignedType);


        //convert the new deadline date + time into a java.util.date Object
        Date newNotificationDateAndTime = Timestamp.valueOf(newDueDate.atTime(newDueTime));

        // ✅ Use the same keys as scheduleTaskDeadline
        JobKey jobKey = JobKey.jobKey("taskJob_"+taskId+"_assignedId_"+assignedId+"_assignedType_"+assignedType,"task-deadlinesReminder");
        TriggerKey triggerKey = TriggerKey.triggerKey("taskJob_"+taskId+"_assignedId_"+assignedId+"_assignedType_"+assignedType,"task-deadlinesReminder");

        JobDetail jobDetail = scheduler.getJobDetail(jobKey);

        if (jobDetail == null){
            scheduleTaskDeadline(taskId,taskName,assignedName,newDueDate,newDueTime,taskCreatorId,taskCreatorType,assignedId,assignedType);
            return;
        }

        logger.info("Found job for taskId=" + taskId + ", assignedId=" + assignedId);

        // Create new trigger with the SAME key but updated time
        Trigger newTrigger = TriggerBuilder.newTrigger()
                .withIdentity(triggerKey)
                .forJob(jobDetail)
                .startAt(newNotificationDateAndTime)
                .withSchedule(SimpleScheduleBuilder.simpleSchedule())
                .build();

        scheduler.rescheduleJob(triggerKey, newTrigger);

        // Update job data (optional, helps track deadlines later)
        jobDetail.getJobDataMap().put("dueDate", newDueDate.toString());
        jobDetail.getJobDataMap().put("dueTime", newDueTime.toString());

        logger.info("Updated deadline for job: " + jobKey + " -> " + newNotificationDateAndTime);
    }
}
