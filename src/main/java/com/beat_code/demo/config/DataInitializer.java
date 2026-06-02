package com.beat_code.demo.config;

import com.beat_code.demo.model.*;
import com.beat_code.demo.model.enums.*;
import com.beat_code.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProblemRepository problemRepository;
    private final ContestRepository contestRepository;
    private final SubmissionRepository submissionRepository;
    private final ProfileRepository profileRepository;
    private final UserRoleRepository userRoleRepository;
    private final SnippetRepository snippetRepository;
    private final TestCaseRepository testCaseRepository;
    private final UpdatesPostRepository updatesPostRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationReadStatusRepository notificationReadStatusRepository;
    private final CollaboratorRepository collaboratorRepository;
    private final ContestProblemRepository contestProblemRepository;
    private final ContestParticipantRepository contestParticipantRepository;
    private final ContestInvitationRepository contestInvitationRepository;
    private final ContestClarificationRepository contestClarificationRepository;
    private final ContestApprovalRequestRepository contestApprovalRequestRepository;
    private final MassAccountCreationRequestRepository massAccountCreationRequestRepository;

       public DataInitializer(UserRepository userRepository, ProblemRepository problemRepository, ContestRepository contestRepository, SubmissionRepository submissionRepository, ProfileRepository profileRepository, UserRoleRepository userRoleRepository, SnippetRepository snippetRepository, TestCaseRepository testCaseRepository, UpdatesPostRepository updatesPostRepository, NotificationRepository notificationRepository, NotificationReadStatusRepository notificationReadStatusRepository, CollaboratorRepository collaboratorRepository, ContestProblemRepository contestProblemRepository, ContestParticipantRepository contestParticipantRepository, ContestInvitationRepository contestInvitationRepository, ContestClarificationRepository contestClarificationRepository, ContestApprovalRequestRepository contestApprovalRequestRepository, MassAccountCreationRequestRepository massAccountCreationRequestRepository) {
        this.userRepository = userRepository;
        this.problemRepository = problemRepository;
        this.contestRepository = contestRepository;
        this.submissionRepository = submissionRepository;
        this.profileRepository = profileRepository;
        this.userRoleRepository = userRoleRepository;
        this.snippetRepository = snippetRepository;
        this.testCaseRepository = testCaseRepository;
        this.updatesPostRepository = updatesPostRepository;
        this.notificationRepository = notificationRepository;
        this.notificationReadStatusRepository = notificationReadStatusRepository;
        this.collaboratorRepository = collaboratorRepository;
        this.contestProblemRepository = contestProblemRepository;
        this.contestParticipantRepository = contestParticipantRepository;
        this.contestInvitationRepository = contestInvitationRepository;
        this.contestClarificationRepository = contestClarificationRepository;
        this.contestApprovalRequestRepository = contestApprovalRequestRepository;
        this.massAccountCreationRequestRepository = massAccountCreationRequestRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            System.out.println("Database already seeded (users present)");
            return;
        }

        // Users
        User nafiul = User.builder()
                .name("Md Nafiul Balade")
                .handle("nafiul")
                .email("nafiul@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        User sabid = User.builder()
                .name("Md Rakibul Islam Sabid")
                .handle("sabid")
                .email("sabid@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        User sadi = User.builder()
                .name("Saif Kabir Sadi")
                .handle("sadi")
                .email("sadi@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        User arif = User.builder()
                .name("Arif Hossain")
                .handle("arif")
                .email("arif@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        User maria = User.builder()
                .name("Maria Gomez")
                .handle("maria")
                .email("maria@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        User pial = User.builder()
                .name("Pial Islam")
                .handle("pial")
                .email("pial@example.com")
                .passwordHash("password")
                .authProvider(AuthProvider.LOCAL)
                .build();

        userRepository.saveAll(List.of(nafiul, sabid, sadi, arif, maria, pial));


        // Problems
        Problem p1 = new Problem();
        p1.setSetter(nafiul);
        p1.setProblemTitle("Two Sum");
        p1.setTimeLimitMs(1000L);
        p1.setProblemStatement("Given an array of integers, return indices of the two numbers such that they add up to a specific target.");
        p1.setDifficulty(ProblemDifficulty.EASY);
        p1.setStatus(ProblemStatus.PUBLIC);

        Problem p2 = new Problem();
        p2.setSetter(sabid);
        p2.setProblemTitle("Longest Increasing Subsequence");
        p2.setTimeLimitMs(2000L);
        p2.setProblemStatement("Find the length of the longest increasing subsequence in an integer array.");
        p2.setDifficulty(ProblemDifficulty.MEDIUM);
        p2.setStatus(ProblemStatus.PUBLIC);

        Problem p3 = new Problem();
        p3.setSetter(arif);
        p3.setProblemTitle("Graph Connectivity");
        p3.setTimeLimitMs(3000L);
        p3.setProblemStatement("Given an undirected graph, determine the number of connected components.");
        p3.setDifficulty(ProblemDifficulty.EASY);
        p3.setStatus(ProblemStatus.PUBLIC);

        Problem p4 = new Problem();
        p4.setSetter(maria);
        p4.setProblemTitle("Matrix Rotation");
        p4.setTimeLimitMs(1500L);
        p4.setProblemStatement("Rotate an N x N matrix by 90 degrees clockwise in-place.");
        p4.setDifficulty(ProblemDifficulty.EASY);
        p4.setStatus(ProblemStatus.DRAFT);

        problemRepository.saveAll(List.of(p1, p2, p3, p4));


        // Contests
        Contest c1 = new Contest();
        c1.setHost(sadi);
        c1.setContestTitle("Weekly Challenge 1");
        c1.setStartDateTime(LocalDateTime.now().minusDays(10));
        c1.setEndDateTime(LocalDateTime.now().minusDays(10).plusHours(3));
        c1.setContestMode(ContestMode.PUBLIC);
        c1.setHostingStatus(HostingStatus.ACCEPTED);

        Contest c2 = new Contest();
        c2.setHost(arif);
        c2.setContestTitle("Monthly Marathon");
        c2.setStartDateTime(LocalDateTime.now().minusDays(30));
        c2.setEndDateTime(LocalDateTime.now().minusDays(30).plusHours(6));
        c2.setContestMode(ContestMode.PRIVATE);
        c2.setHostingStatus(HostingStatus.PENDING);

        contestRepository.saveAll(List.of(c1, c2));


        // Profiles
        Profile prof1 = new Profile();
        prof1.setUser(nafiul);
        prof1.setAvatarUrl(null);
        prof1.setBio("Competitive programmer and CS student.");
        prof1.setInstitution("University");
        prof1.setCity("City A");
        prof1.setCountry("Country X");
        prof1.setSolvePoints(120);
        prof1.setContributionPoints(15);

        Profile prof2 = new Profile();
        prof2.setUser(sabid);
        prof2.setBio("Enjoys algorithm design and mentoring.");
        prof2.setSolvePoints(90);

        Profile prof3 = new Profile();
        prof3.setUser(arif);
        prof3.setBio("Backend engineer and graph enthusiast.");
        prof3.setSolvePoints(45);

        Profile prof4 = new Profile();
        prof4.setUser(maria);
        prof4.setBio("Frontend dev who loves puzzles.");
        prof4.setSolvePoints(60);

        profileRepository.saveAll(List.of(prof1, prof2, prof3, prof4));


        // User roles
        UserRole role1 = new UserRole();
        role1.setUser(sadi);
        role1.setRole(RoleType.ADMIN);

        UserRole role2 = new UserRole();
        role2.setUser(sabid);
        role2.setRole(RoleType.GENERAL);

        UserRole role3 = new UserRole();
        role3.setUser(maria);
        role3.setRole(RoleType.GENERAL);

        userRoleRepository.saveAll(List.of(role1, role2, role3));


        // Snippets
        Snippet sn = new Snippet();
        sn.setOwner(nafiul);
        sn.setSnippetTitle("Binary Search");
        sn.setLanguageCode("java");
        sn.setSnippetCode("public int bsearch(...) { return -1; }");

        Snippet sn2 = new Snippet();
        sn2.setOwner(maria);
        sn2.setSnippetTitle("Matrix Rotate JS");
        sn2.setLanguageCode("javascript");
        sn2.setSnippetCode("function rotate(m){/*...*/}");

        Snippet sn3 = new Snippet();
        sn3.setOwner(arif);
        sn3.setSnippetTitle("DFS Recursive");
        sn3.setLanguageCode("python");
        sn3.setSnippetCode("def dfs(u, g, vis): ...");

        snippetRepository.saveAll(List.of(sn, sn2, sn3));


        // Test cases
        TestCase tc1 = new TestCase();
        tc1.setProblem(p1);
        tc1.setContributor(sabid);
        tc1.setInputText("[2,7,11,15], target=9");
        tc1.setOutputText("[0,1]");
        tc1.setIsSample(true);

        TestCase tc2 = new TestCase();
        tc2.setProblem(p3);
        tc2.setContributor(arif);
        tc2.setInputText("n=4, edges=[1-2,2-3]");
        tc2.setOutputText("2");
        tc2.setIsSample(true);

        TestCase tc3 = new TestCase();
        tc3.setProblem(p4);
        tc3.setContributor(maria);
        tc3.setInputText("[[1,2],[3,4]]");
        tc3.setOutputText("[[3,1],[4,2]]");
        tc3.setIsSample(false);

        testCaseRepository.saveAll(List.of(tc1, tc2, tc3));


        // Updates posts
        UpdatesPost up = new UpdatesPost();
        up.setPostType(PostType.ANNOUNCEMENT);
        up.setPostTitle("Welcome to BeatCode");
        up.setPostDescription("Platform seeded with sample data.");


        UpdatesPost up2 = new UpdatesPost();
        up2.setPostType(PostType.INFORMATION);
        up2.setPostTitle("New problems added");
        up2.setPostDescription("Several beginner-friendly problems now available.");

        updatesPostRepository.saveAll(List.of(up, up2));


        // Notifications
        Notification n1 = new Notification();
        n1.setTargetReceiver(TargetReceiver.EVERYONE);
        n1.setNotificationType(NotificationType.ANNOUNCEMENT);
        n1.setNotificationTitle("Maintenance");
        n1.setNotificationBody("Scheduled maintenance tonight.");


        Notification n2 = new Notification();
        n2.setTargetReceiver(TargetReceiver.INDIVIDUAL);
        n2.setNotificationType(NotificationType.INFORMATION);
        n2.setNotificationTitle("Problem Reviewed");
        n2.setNotificationBody("Your problem has been reviewed.");
        n2.setUser(arif);

        notificationRepository.saveAll(List.of(n1, n2));

        NotificationReadStatus nrs = new NotificationReadStatus();
        nrs.setNotification(n1);
        nrs.setUser(nafiul);
        nrs.setStatus(ReadStatus.UNREAD);

        NotificationReadStatus nrs2 = new NotificationReadStatus();
        nrs2.setNotification(n2);
        nrs2.setUser(arif);
        nrs2.setStatus(ReadStatus.READ);

        notificationReadStatusRepository.saveAll(List.of(nrs, nrs2));


        // Collaborators
        Collaborator coll = new Collaborator();
        coll.setResourceType(ResourceType.PROBLEM);
        coll.setProblem(p1);
        coll.setCollaborator(sabid);
        coll.setStatus(CollaboratorStatus.ACCEPTED);

        Collaborator coll2 = new Collaborator();
        coll2.setResourceType(ResourceType.PROBLEM);
        coll2.setProblem(p2);
        coll2.setCollaborator(maria);
        coll2.setStatus(CollaboratorStatus.PENDING);

        collaboratorRepository.saveAll(List.of(coll, coll2));


        // Contest problem mapping
        ContestProblem cp = new ContestProblem();
        cp.setContest(c1);
        cp.setProblem(p1);

        ContestProblem cp2 = new ContestProblem();
        cp2.setContest(c2);
        cp2.setProblem(p2);

        ContestProblem cp3 = new ContestProblem();
        cp3.setContest(c1);
        cp3.setProblem(p3);

        contestProblemRepository.saveAll(List.of(cp, cp2, cp3));


        // Contest participants
        ContestParticipant part = new ContestParticipant();
        part.setContest(c1);
        part.setParticipant(nafiul);
        part.setParticipantRole(ParticipantRole.CONTESTANT);

        ContestParticipant part2 = new ContestParticipant();
        part2.setContest(c2);
        part2.setParticipant(pial);
        part2.setParticipantRole(ParticipantRole.COLLABORATOR);

        contestParticipantRepository.saveAll(List.of(part, part2));


        // Invitations
        ContestInvitation inv = new ContestInvitation();
        inv.setContest(c1);
        inv.setUser(sabid);
        inv.setInvitedBy(sadi);
        inv.setInvitationStatus(InvitationStatus.PENDING);

        ContestInvitation inv2 = new ContestInvitation();
        inv2.setContest(c2);
        inv2.setUser(maria);
        inv2.setInvitedBy(arif);
        inv2.setInvitationStatus(InvitationStatus.ACCEPTED);

        contestInvitationRepository.saveAll(List.of(inv, inv2));


        // Clarifications
        ContestClarification clar = new ContestClarification();
        clar.setContest(c1);
        clar.setContestant(nafiul);
        clar.setQueryText("Is there any constraint on n?");
        clar.setClarificationText(null);

        ContestClarification clar2 = new ContestClarification();
        clar2.setContest(c2);
        clar2.setContestant(maria);
        clar2.setQueryText("Will editorials be available?");
        clar2.setClarificationText("Yes, after the contest.");

        contestClarificationRepository.saveAll(List.of(clar, clar2));


        // Approval requests
        ContestApprovalRequest appr = new ContestApprovalRequest();
        appr.setContest(c1);
        appr.setRequestLetter("Please approve contest");

        ContestApprovalRequest appr2 = new ContestApprovalRequest();
        appr2.setContest(c2);
        appr2.setRequestLetter("Requesting approval for private marathon");

        contestApprovalRequestRepository.saveAll(List.of(appr, appr2));


        // Mass account creation requests
        MassAccountCreationRequest mar = new MassAccountCreationRequest();
        mar.setContest(c1);
        mar.setRequiredAccounts(10);
        mar.setCsv("name,email\nuser1,u1@example.com");
        mar.setRequestLetter("Need 10 accounts for participants");
        mar.setRequestStatus(RequestStatus.PENDING);

        MassAccountCreationRequest mar2 = new MassAccountCreationRequest();
        mar2.setContest(c2);
        mar2.setRequiredAccounts(3);
        mar2.setCsv("name,email\nteam1,t1@example.com");
        mar2.setRequestLetter("Small team accounts");
        mar2.setRequestStatus(RequestStatus.ACCEPTED);

        massAccountCreationRequestRepository.saveAll(List.of(mar, mar2));


        // Submissions (variety)
        Submission s1 = new Submission();
        s1.setProblem(p1);
        s1.setUser(nafiul);
        s1.setLanguageCode("java");
        s1.setSolutionCode("// solution code");
        s1.setSubmittedAt(LocalDateTime.now().minusDays(9));
        s1.setVerdict(Verdict.ACCEPTED);
        s1.setExecutionTime(120L);
        s1.setMemoryUsage(32);

        Submission s2 = new Submission();
        s2.setProblem(p2);
        s2.setUser(sabid);
        s2.setLanguageCode("python");
        s2.setSolutionCode("# solution code");
        s2.setSubmittedAt(LocalDateTime.now().minusDays(1));
        s2.setVerdict(Verdict.WRONG_ANSWER);
        s2.setExecutionTime(0L);
        s2.setMemoryUsage(0);

        Submission s3 = new Submission();
        s3.setProblem(p3);
        s3.setUser(arif);
        s3.setLanguageCode("cpp");
        s3.setSolutionCode("// dfs solution");
        s3.setSubmittedAt(LocalDateTime.now().minusDays(2));
        s3.setVerdict(Verdict.ACCEPTED);
        s3.setExecutionTime(250L);
        s3.setMemoryUsage(64);

        Submission s4 = new Submission();
        s4.setProblem(p4);
        s4.setUser(maria);
        s4.setLanguageCode("javascript");
        s4.setSolutionCode("// rotate matrix");
        s4.setSubmittedAt(LocalDateTime.now().minusHours(5));
        s4.setVerdict(Verdict.TIME_LIMIT_EXCEEDED);
        s4.setExecutionTime(1500L);
        s4.setMemoryUsage(128);

        submissionRepository.saveAll(List.of(s1, s2, s3, s4));

        System.out.println("Database Seeded Successfully!");
    }

}
