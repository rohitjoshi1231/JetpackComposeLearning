package com.alpha.jetpackcomposelearning

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

data class ProfileData(var postNum: Long, var followersNum: Long, var followingNum: Long)
data class UserData(
    var userName: String,
    var name: String,
    var location: String,
    var highLights: MutableMap<String, Int>,
    var posts: ArrayList<Int?>
)

@Composable
fun ProfileCard(
    modifier: Modifier = Modifier,
    profileData: ProfileData,
    userData: UserData,
    onBackClick: () -> Unit,
    onFollowClick: () -> Unit,
    onMessageClick: () -> Unit,
) {
    Box(modifier) {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            IconButton(
                onClick = onBackClick, modifier = modifier.statusBarsPadding()
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            TextFollowers(
                data = "@${userData.userName}",
                modifier = modifier
                    .statusBarsPadding()
                    .align(Alignment.CenterVertically),
                weight = FontWeight.Bold,
                size = 20
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
                )
                .align(Alignment.TopCenter)
                .padding(top = 20.dp)
        ) {
            Profile(modifier, profileData, userData, onFollowClick, onMessageClick)
        }
    }

}

@Composable
fun Profile(
    modifier: Modifier,
    profileData: ProfileData,
    userData: UserData,
    onFollowClick: () -> Unit,
    onMessageClick: () -> Unit,
) {
    Column(
        modifier
            .padding(top = 16.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)
            .fillMaxSize()
    ) {
        // top data row
        Row(
            modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.user_man),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .padding(16.dp)
                    .border(width = 1.dp, Color.Black, CircleShape)
                    .clip(CircleShape)
                    .size(72.dp),
            )

            Row(
                modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProfileStat(number = numberConverter(profileData.postNum), label = "posts")
                ProfileStat(number = numberConverter(profileData.followersNum), label = "followers")
                ProfileStat(number = numberConverter(profileData.followingNum), label = "following")

            }
        }

        // Name and Location
        TextFollowers(
            userData.name,
            weight = FontWeight.Bold,
            size = 18,
            modifier = modifier.padding(start = 16.dp)
        )
        LocationTrey(
            location = userData.location
        )
        // Follow Card
        Row(
            modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                shape = ButtonDefaults.filledTonalShape,
                onClick = onFollowClick,
                modifier = modifier.size(width = 130.dp, height = 40.dp),
                elevation = ButtonDefaults.buttonElevation(8.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White, containerColor = colorResource(R.color.yellow)
                ),
            ) {
                Text("Follow")
            }


            Button(
                shape = ButtonDefaults.filledTonalShape,
                modifier = modifier.size(width = 130.dp, height = 40.dp),
                onClick = onMessageClick,
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White, containerColor = colorResource(R.color.yellow)
                )
            ) {
                Text("Message")
            }
        }


        // highlights

        LazyRow {
            items(userData.highLights.entries.toList()) { entry ->
                HighLightsCard(
                    image = entry.value,
                    label = entry.key.toString(),
                    modifier = modifier.padding(16.dp)
                )
            }

        }

        // tabs

        var selectedTab by remember { mutableIntStateOf(0) }
        var tabs = listOf<String>("Photos", "Tagged")
        val icons = listOf(Icons.Default.List, Icons.Default.AccountBox)
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    icon = { Icon(icons[index], contentDescription = title) },
                    text = { Text(title) })
            }
        }

        // Grid

        LazyVerticalGrid(

            columns = GridCells.Fixed(3),
            modifier.fillMaxWidth(),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(userData.posts) { item ->
                Image(
                    painter = if (item != null) painterResource(item) else painterResource(R.drawable.placeholder_img),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                        .width(120.dp)
                        .height(120.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
    }
}

@Composable
fun HighLightsCard(modifier: Modifier = Modifier, image: Int, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .clip(CircleShape)
                .border(width = 1.dp, Color.Black, CircleShape)
                .size(64.dp)
        )
        TextFollowers(label, weight = FontWeight.Normal, size = 16)
    }

}

@Composable
fun LocationTrey(modifier: Modifier = Modifier, location: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = null,
            tint = Color.Gray,
            modifier = modifier
                .size(width = 36.dp, height = 36.dp)
                .padding(start = 16.dp)
        )
        TextFollowers(
            location, weight = FontWeight.Normal, size = 17
        )
    }
}

@Composable
fun ProfileStat(number: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        TextFollowers(
            number, weight = FontWeight.Bold, size = 20,
        )
        TextFollowers(label, weight = FontWeight.Normal, size = 16)
    }
}

fun numberConverter(number: Long): String {
    return when {
        number >= 1_000_000_000 -> String.format(Locale.US, "%.1fB", number / 1_000_000_000.0)
        number >= 1_000_000 -> String.format(Locale.US, "%.1fM", number / 1_000_000.0)
        number >= 1_000 -> String.format(Locale.US, "%.1fK", number / 1_000.0)
        else -> number.toString()
    }.replace(".0", "")
}

@Composable
fun TextFollowers(data: String, modifier: Modifier = Modifier, weight: FontWeight, size: Int) {
    Text(
        modifier = modifier,
        text = data,
        color = Color.Black,
        fontSize = size.sp,
        fontWeight = weight,
        fontStyle = FontStyle.Normal,
        textAlign = TextAlign.Center
    )

}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun ProfilePreview() {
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
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)
    postList.add(R.drawable.exclusive)

    val user = UserData("tsamantarmani", "Tsamanta Armani", "New Zealand", highlights, postList)
    ProfileCard(modifier = Modifier, profile, user, {}, {}, {})
}