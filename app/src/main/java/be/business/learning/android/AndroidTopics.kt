package be.business.learning.android

import be.business.learning.shared.LearningTopic
import be.business.learning.shared.TopicCategory
import be.business.learning.shared.TopicSection

/**
 * Android platform topics for the in-app learning catalog.
 *
 * Each topic is written in plain language first, then backed by code references
 * so the screen works both as a study guide and as a navigation aid.
 */
val androidTopics = listOf(
    LearningTopic(
        id = "activity-lifecycle",
        title = "Activity Lifecycle",
        category = TopicCategory.ANDROID,
        summary = "An activity moves through creation, visibility, focus, background, and destruction.",
        beginnerExplanation = "Think of an activity as one screen of your app. Android can pause, stop, recreate, or destroy that screen depending on navigation, rotation, memory pressure, and multitasking.",
        whyItMatters = "If you store data or run work in the wrong lifecycle method, users lose state, waste battery, or see duplicated work.",
        keyPoints = listOf(
            "Use `onCreate()` for one-time setup such as reading intent data and calling `setContent()`.",
            "Use `onStart()` and `onStop()` for work tied to visibility.",
            "Use `onResume()` and `onPause()` for work tied to user interaction.",
            "Use `onSaveInstanceState()` for small UI state needed after process recreation.",
            "Avoid starting long work directly from lifecycle methods without lifecycle-aware scopes."
        ),
        sections = listOf(
            TopicSection("What Android is doing", "Android treats activities as disposable UI containers. If the system needs memory, it may destroy a stopped activity and recreate it later."),
            TopicSection("Common mistake", "Using only local variables for form state. Rotation or process death will clear them unless you save state."),
            TopicSection("In this app", "The existing HomeActivity logs lifecycle transitions and restores simple state to show the order of callbacks.")
        ),
        codeExample = """
            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                username = intent.getStringExtra("Name").orEmpty()
                emailAddress = savedInstanceState?.getString("lastname").orEmpty()
                setContent { HomeView(...) }
            }

            override fun onSaveInstanceState(outState: Bundle) {
                outState.putString("lastname", emailAddress)
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Rotate the device and confirm which values survive.",
            "Move one setup call from `onCreate()` to `onStart()` and observe the duplicate behavior.",
            "Add a timestamp to each callback log and compare the order."
        ),
        relatedFiles = listOf(
            "activities/HomeActivity.kt"
        )
    ),
    LearningTopic(
        id = "intents-navigation",
        title = "Intents and Navigation",
        category = TopicCategory.ANDROID,
        summary = "Intents are message objects used to open screens or request an action from the system.",
        beginnerExplanation = "An explicit intent is like telling a taxi the exact address. An implicit intent is like saying 'take me to a coffee shop' and letting the system decide which app can handle it.",
        whyItMatters = "Intents connect activities, services, and receivers. They are one of the oldest and most important Android communication tools.",
        keyPoints = listOf(
            "Use explicit intents for screens and services inside your own app.",
            "Use implicit intents when the system or another app should choose the handler.",
            "Extras carry small pieces of data such as an ID or a title.",
            "Always verify an implicit intent can resolve before launching it."
        ),
        sections = listOf(
            TopicSection("Explicit intent", "You name the target component directly, which makes the result predictable."),
            TopicSection("Implicit intent", "You provide action and data. Android matches installed apps that advertise support for it."),
            TopicSection("Safety", "For email, maps, camera, and browser examples, check `resolveActivity()` before calling `startActivity()`.")
        ),
        codeExample = """
            val explicit = Intent(this, HomeActivity::class.java).apply {
                putExtra("Name", "Majid")
            }
            startActivity(explicit)

            val implicit = Intent(Intent.ACTION_VIEW).apply {
                data = "https://developer.android.com".toUri()
            }
            startActivity(implicit)
        """.trimIndent(),
        practiceIdeas = listOf(
            "Pass a user ID through extras and display it on the next screen.",
            "Add a chooser for a share intent.",
            "Try opening a URL and an email action, then compare the behavior."
        ),
        relatedFiles = listOf(
            "intents/Intents.kt",
            "activities/HomeActivity.kt"
        )
    ),
    LearningTopic(
        id = "broadcast-receivers",
        title = "Broadcast Receivers",
        category = TopicCategory.ANDROID,
        summary = "Broadcast receivers react to system or app events without needing a visible screen.",
        beginnerExplanation = "A broadcast is like an announcement over a speaker. Receivers listen for the announcements they care about and ignore the rest.",
        whyItMatters = "Receivers are useful for battery changes, boot events, alarms, download completion, and simple app-wide events.",
        keyPoints = listOf(
            "A receiver can be declared in the manifest or registered at runtime.",
            "System broadcasts come from Android; custom broadcasts come from your app or another app.",
            "Modern Android is stricter with implicit custom broadcasts, so explicit targeting is safer for demos.",
            "Receivers should stay lightweight and hand off long work to WorkManager or a service."
        ),
        sections = listOf(
            TopicSection("Manifest receiver", "Use this when the receiver must exist even if no activity is running."),
            TopicSection("Runtime receiver", "Use this when the receiver only matters while a screen is visible."),
            TopicSection("This app's example", "The app listens for `BATTERY_LOW` and for a custom explicit broadcast so you can trace both paths clearly in Logcat.")
        ),
        codeExample = """
            val intent = Intent(context, BroadCastReceiver::class.java).apply {
                action = Actions.CUSTOM_BROADCAST
                putExtra("data", "Hello from the app")
            }
            context.sendBroadcast(intent)
        """.trimIndent(),
        practiceIdeas = listOf(
            "Change the payload string and confirm it appears in Logcat.",
            "Register a runtime receiver from an activity and compare it with the manifest receiver.",
            "Move heavy work out of `onReceive()` and into WorkManager."
        ),
        relatedFiles = listOf(
            "broadcast/BroadCastReceiver.kt",
            "MainActivity.kt",
            "services/BatteryService.kt"
        )
    ),
    LearningTopic(
        id = "services",
        title = "Services and Foreground Services",
        category = TopicCategory.ANDROID,
        summary = "Services keep work running when no screen is visible, but they must follow strict lifecycle and notification rules.",
        beginnerExplanation = "A service is not a screen. It is a component that keeps doing work in the background, like playing music or downloading a file.",
        whyItMatters = "Long-running work that users care about should not be tied to a visible activity. Foreground services also help Android explain active background work to the user.",
        keyPoints = listOf(
            "Use a foreground service for long-running user-visible work such as a file download.",
            "Start foreground work quickly with a notification so the system does not kill it.",
            "Own a dedicated coroutine scope inside the service and cancel it in `onDestroy()`.",
            "Expose progress through flows or notifications instead of holding activity references."
        ),
        sections = listOf(
            TopicSection("Regular service", "Works for short internal tasks but is easy for the system to stop when the app is backgrounded."),
            TopicSection("Foreground service", "Required for tasks the user expects to continue, especially media, navigation, calls, and visible downloads."),
            TopicSection("This app's example", "DownloadService downloads a file and updates both a notification and a `StateFlow` with progress.")
        ),
        codeExample = """
            override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
                startForeground(1, buildNotification("Downloading file...", ongoing = true))
                serviceScope.launch {
                    downloadFile(fileUrl, fileName)
                }
                return START_NOT_STICKY
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Pause the app during a download and verify progress continues.",
            "Cancel the service and confirm the scope is cancelled.",
            "Add retry behavior for a network failure."
        ),
        relatedFiles = listOf(
            "services/BatteryService.kt",
            "services/DownloadService.kt"
        )
    ),
    LearningTopic(
        id = "workmanager",
        title = "WorkManager",
        category = TopicCategory.ANDROID,
        summary = "WorkManager is for guaranteed background work that should survive process death and respect device constraints.",
        beginnerExplanation = "If a task must still happen even after the user leaves the app, WorkManager is usually the safest default.",
        whyItMatters = "Uploads, sync, cleanup, and deferred tasks are more reliable in WorkManager than in an activity or service alone.",
        keyPoints = listOf(
            "Use `CoroutineWorker` when your task uses suspend functions.",
            "Declare constraints such as charging, unmetered network, or battery not low.",
            "Use input data for small parameters and progress APIs for updates.",
            "Expedited work asks Android to run sooner but may fall back to regular work."
        ),
        sections = listOf(
            TopicSection("One-time work", "Runs once when constraints are satisfied."),
            TopicSection("Periodic work", "Runs repeatedly on a schedule for maintenance or sync."),
            TopicSection("This app's example", "HomeActivity builds a one-time request and observes work state with a Flow.")
        ),
        codeExample = """
            val request = OneTimeWorkRequestBuilder<WorkBasic>()
                .setConstraints(constraints)
                .setInputData(workDataOf("name" to "Majid"))
                .setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
                .build()

            WorkManager.getInstance(context).enqueue(request)
        """.trimIndent(),
        practiceIdeas = listOf(
            "Add output data from the worker and display it in the UI.",
            "Try battery and network constraints to see when work is delayed.",
            "Convert the example into periodic sync work."
        ),
        relatedFiles = listOf(
            "workmanager/WorkBasic.kt",
            "workmanager/DownloadWorker.kt",
            "activities/HomeActivity.kt"
        )
    ),
    LearningTopic(
        id = "content-provider",
        title = "Content Providers",
        category = TopicCategory.ANDROID,
        summary = "A content provider exposes structured app data through URIs so other components or apps can query it safely.",
        beginnerExplanation = "A content provider is like a controlled front desk for your data. Instead of exposing your database directly, you expose approved operations through URIs.",
        whyItMatters = "Android system apps and many libraries use providers for contacts, media, files, and document access.",
        keyPoints = listOf(
            "Providers use URIs such as `content://authority/path`.",
            "Consumers usually talk to a provider through `ContentResolver`.",
            "A provider can support query, insert, update, and delete.",
            "Use providers when data should be shared across process boundaries or with system integrations."
        ),
        sections = listOf(
            TopicSection("Authority", "The authority uniquely names the provider, similar to a package name for the shared data API."),
            TopicSection("URIs and MIME types", "The path chooses a table or item. MIME types help Android understand whether a URI points to one item or many."),
            TopicSection("Practical use", "Even if you do not build your own provider yet, you will often read from system providers like contacts, media, or documents.")
        ),
        codeExample = """
            val projection = arrayOf(ContactsContract.Contacts.DISPLAY_NAME_PRIMARY)
            val cursor = contentResolver.query(
                ContactsContract.Contacts.CONTENT_URI,
                projection,
                null,
                null,
                null
            )
        """.trimIndent(),
        practiceIdeas = listOf(
            "Read one field from the Contacts provider after requesting permission.",
            "Create a tiny sample provider around a Room table.",
            "Map provider URIs to meaningful constants instead of hard-coded strings."
        ),
        relatedFiles = listOf(
            "learning/android/README.md"
        )
    ),
    LearningTopic(
        id = "permissions-storage",
        title = "Permissions, Storage, and App Safety",
        category = TopicCategory.ANDROID,
        summary = "Android protects user data through runtime permissions, scoped storage, and component visibility rules.",
        beginnerExplanation = "The app should ask for access only when it truly needs it, explain why, and use the least powerful storage or permission option that solves the problem.",
        whyItMatters = "Permission mistakes lead to crashes, Play Store issues, poor trust, and broken features across Android versions.",
        keyPoints = listOf(
            "Dangerous permissions must be requested at runtime.",
            "Prefer app-specific storage or MediaStore over raw external storage paths.",
            "Check if a permission is still needed on the current Android version.",
            "Use explicit component exports and avoid accidental exposure."
        ),
        sections = listOf(
            TopicSection("Runtime permission flow", "Check current grant, show rationale if needed, request permission, then handle denial gracefully."),
            TopicSection("Scoped storage", "Modern Android limits broad filesystem access. MediaStore and app-specific directories are the usual answer."),
            TopicSection("Security mindset", "Every exported activity, service, receiver, or provider should be intentional.")
        ),
        codeExample = """
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
            } else {
                Toast.makeText(context, "No app found", Toast.LENGTH_SHORT).show()
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Audit every manifest component for `exported` behavior.",
            "Replace one direct storage path with MediaStore or app-specific storage.",
            "Add a permission rationale message before a request."
        ),
        relatedFiles = listOf(
            "services/DownloadService.kt",
            "app/src/main/AndroidManifest.xml"
        )
    )
)
