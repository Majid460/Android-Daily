package be.business.androidessentials.fragments

import androidx.fragment.app.Fragment

/*
* Fragments
*
* A Fragment is a reusable piece of UI and behavior that lives inside an activity.
* Before Compose became common, fragments were one of the main ways to build
* modular Android screens.
*
* Even in modern Android, fragments are still relevant because:
* - many existing apps use them
* - navigation libraries support them
* - ViewPager and hybrid apps still depend on them
* - many libraries and examples still expose fragment-based APIs
*
* Important ideas:
* 1. A fragment has its own lifecycle, but it is hosted by an activity.
* 2. A fragment view lifecycle is different from the fragment lifecycle.
* 3. Avoid holding view references after onDestroyView().
*
* Beginner explanation:
* - Activity = full screen container
* - Fragment = a piece inside the screen
* - You can swap fragments inside one activity
* */
class FragmentBasics : Fragment()

/*
* Common lifecycle callbacks:
* - onCreate()
* - onCreateView()
* - onViewCreated()
* - onDestroyView()
*
* Typical XML-era example:
*
* class UserFragment : Fragment(R.layout.fragment_user) {
*     override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
*         super.onViewCreated(view, savedInstanceState)
*         // bind views, set listeners, collect state
*     }
* }
*
* In Compose projects, fragments are less central, but you should still know them
* because a lot of Android codebases are mixed or legacy.
* */
