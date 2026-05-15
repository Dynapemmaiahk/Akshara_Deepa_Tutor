package com.aksharadeeptutor.ui.fragment

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.aksharadeeptutor.R

public class DashboardFragmentDirections private constructor() {
  public companion object {
    public fun actionDashboardToSyllabus(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_syllabus)

    public fun actionDashboardToStrengthMap(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_strengthMap)
  }
}
