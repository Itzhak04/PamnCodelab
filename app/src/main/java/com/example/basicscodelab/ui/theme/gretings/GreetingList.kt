package com.example.basicscodelab.ui.theme.gretings

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.basicscodelab.ui.theme.greetings.GreetingCard

@Composable
fun GreetingList(
    names: List<String> = List(100) { "Person $it" },
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.padding(vertical = 4.dp)) {
        items(items = names) { name ->
            GreetingCard(name = name)
        }
    }
}
