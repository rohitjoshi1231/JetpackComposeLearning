package com.alpha.jetpackcomposelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Modifier
import com.alpha.jetpackcomposelearning.ui.theme.JetpackComposeLearningTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val profile = ProfileData(365, 100_000, 99)
        var highlights = HashMap<String, Int>()
        highlights.put("Exclusive", R.drawable.exclusive)
        highlights.put("Sydney", R.drawable.sydney)
        highlights.put("Swiss", R.drawable.swiss)
        highlights.put("Nepal", R.drawable.nepal)

        val postList = ArrayList<Int?>()
        postList.add(R.drawable.exclusive)
        postList.add(R.drawable.user_man)
        postList.add(R.drawable.sydney)
        postList.add(R.drawable.swiss)
        postList.add(R.drawable.nepal)
        postList.add(R.drawable.dog)
        postList.add(R.drawable.sparrow)
        postList.add(R.drawable.sea)
        postList.add(R.drawable.arcades)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)
        postList.add(null)

        val user = UserData("tsamantarmani", "Tsamanta Armani", "New Zealand", highlights, postList)


        setContent {
            JetpackComposeLearningTheme {
                ProfileCard(modifier = Modifier, profile, user, {}, {}, {})
            }
        }
    }


}


