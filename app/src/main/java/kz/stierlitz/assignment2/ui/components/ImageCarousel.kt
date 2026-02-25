    package kz.stierlitz.assignment2.ui.components

    import androidx.compose.foundation.ExperimentalFoundationApi
    import androidx.compose.foundation.Image
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.foundation.layout.width
    import androidx.compose.foundation.layout.wrapContentHeight
    import androidx.compose.foundation.layout.wrapContentWidth
    import androidx.compose.foundation.pager.HorizontalPager
    import androidx.compose.foundation.pager.rememberPagerState
    import androidx.compose.foundation.shape.CircleShape
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.LaunchedEffect
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.draw.clip
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.layout.ContentScale
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.unit.dp
    import kotlinx.coroutines.delay
    import kotlinx.coroutines.yield

    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    fun ImageCarousel(modifier: Modifier = Modifier, images: List<Int>) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(257.dp)
                .clip(RoundedCornerShape(16.dp)),

            ) {
            val pageCount = images.size
            val pagerState = rememberPagerState { pageCount }

            LaunchedEffect(Unit) {
                while (true) {
                    yield()
                    delay((5000..8000).random().toLong())
                    val nextPage = (pagerState.currentPage + 1) % pageCount
                    pagerState.animateScrollToPage(nextPage)
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .height(257.dp),
            ) { page ->
                Image(
                    painter = painterResource(id = images[page]),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(257.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Row(
                Modifier
                    .wrapContentHeight()
                    .wrapContentWidth()
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 8.dp)
                    .background(Color.White, shape = RoundedCornerShape(5.dp)),
                horizontalArrangement = Arrangement.Center
            ) {
                Spacer(Modifier.width(8.dp))
                //val imageCount = if (pagerState.pageCount > 5) 5 else pagerState.pageCount
                repeat(pagerState.pageCount) { iteration ->
                    val color =
                        if (pagerState.currentPage == iteration) Color.Black else Color.Black.copy(
                            alpha = 0.17f
                        )
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 2.5.dp, vertical = 5.dp)
                            .clip(CircleShape)
                            .background(color)
                            .size(7.dp)
                    )
                }
                Spacer(Modifier.width(8.dp))
            }
        }
    }