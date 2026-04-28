package service.mattwithersconsult.app.ui.composable.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import service.mattwithersconsult.app.R
import service.mattwithersconsult.app.data.model.ServiceModel
import service.mattwithersconsult.app.ui.composable.shared.TMWRSContentWrapper
import service.mattwithersconsult.app.ui.composable.shared.TMWRSEmptyView
import service.mattwithersconsult.app.ui.state.DataUiState
import service.mattwithersconsult.app.ui.theme.TMWRSAccent
import service.mattwithersconsult.app.ui.theme.TMWRSBorder
import service.mattwithersconsult.app.ui.theme.TMWRSMuted
import service.mattwithersconsult.app.ui.theme.TMWRSPrimary
import service.mattwithersconsult.app.ui.viewmodel.ServiceViewModel
import org.koin.androidx.compose.koinViewModel

private data class CarouselItem(val imageRes: Int, val title: String, val subtitle: String)

private val carouselItems = listOf(
    CarouselItem(R.drawable.carousel1, "Strategic Planning", "Transform your business with data-driven strategies"),
    CarouselItem(R.drawable.carousel2, "Operational Excellence", "Streamline processes for maximum efficiency"),
    CarouselItem(R.drawable.carousel3, "Leadership Development", "Cultivate tomorrow's leaders today"),
)

private data class Article(val title: String, val excerpt: String, val fullText: String)

private val articles = listOf(
    Article(
        title = "The Future of Strategic Consulting",
        excerpt = "How AI and data analytics are reshaping management consultancy in 2026 and beyond.",
        fullText = "The management consulting industry stands at a pivotal crossroads. As artificial intelligence and advanced data analytics reshape every sector of the global economy, the consulting profession itself must evolve to remain relevant and valuable.\n\nTraditional consulting models relied heavily on experienced practitioners applying proven frameworks to recurring business challenges. While this approach delivered consistent results, it often lacked the precision and speed that modern business environments demand. Today, the most effective consultancies combine deep human expertise with powerful analytical tools to deliver insights that neither could achieve alone.\n\nData-driven decision making has moved from a competitive advantage to a baseline expectation. Clients now expect their consultants to support recommendations with robust quantitative analysis, predictive modelling, and real-time market intelligence. This shift demands that consultants develop new competencies in data science, machine learning interpretation, and digital strategy.\n\nHowever, technology alone cannot replace the nuanced understanding that experienced consultants bring to complex organisational challenges. The human elements of consulting — building trust, navigating political dynamics, facilitating difficult conversations, and inspiring change — remain irreplaceable. The future belongs to consultancies that can seamlessly blend technological capability with interpersonal excellence.\n\nAt Matt Withers Consult, we embrace this evolution. Our approach integrates cutting-edge analytical tools with decades of hands-on experience in organisational transformation. We believe that the most powerful consulting engagements occur when data illuminates the path and human wisdom guides the journey."
    ),
    Article(
        title = "Building Resilient Organisations",
        excerpt = "Five key principles for creating organisations that thrive through uncertainty and change.",
        fullText = "In an era of unprecedented disruption, organisational resilience has become the defining characteristic of companies that not only survive but thrive through periods of uncertainty. Building this resilience requires a deliberate, strategic approach that goes far beyond simple contingency planning.\n\nThe first principle is adaptive leadership. Leaders must cultivate the ability to make sound decisions with incomplete information, pivoting strategy when circumstances demand while maintaining clear communication with stakeholders at every level. This requires emotional intelligence, strategic vision, and the courage to challenge established assumptions.\n\nSecond, resilient organisations invest in diversified capabilities. Rather than optimising exclusively for efficiency, they maintain strategic flexibility by developing multiple competencies, revenue streams, and operational approaches. This diversification creates natural buffers against market volatility and industry disruption.\n\nThird, a culture of continuous learning forms the foundation of organisational resilience. Companies that encourage experimentation, tolerate intelligent failure, and systematically capture lessons learned can adapt more quickly to changing conditions. This learning culture must be embedded in everyday operations, not relegated to occasional training programmes.\n\nFourth, strong stakeholder relationships provide crucial support during challenging times. Organisations that invest in deep partnerships with customers, suppliers, employees, and communities build reservoirs of goodwill that prove invaluable when navigating crises.\n\nFinally, resilient organisations embrace transparency and honest self-assessment. They regularly evaluate their vulnerabilities, test their assumptions, and challenge their strategic direction. At Matt Withers Consult, we help organisations build these pillars of resilience through comprehensive assessment and implementation support."
    ),
    Article(
        title = "Leadership in the Digital Age",
        excerpt = "Why traditional leadership models need evolution and what effective digital-era leadership looks like.",
        fullText = "The digital revolution has fundamentally transformed what it means to be an effective leader. Traditional command-and-control hierarchies are giving way to networked, agile organisational structures that demand entirely new leadership competencies and mindsets.\n\nDigital-era leaders must first master the art of leading distributed teams. With remote and hybrid work becoming standard practice, the ability to build trust, maintain engagement, and drive performance across physical distances has become essential. This requires intentional communication strategies, digital collaboration tools, and a focus on outcomes rather than presence.\n\nEqually important is digital fluency. While leaders need not be technical experts, they must understand enough about emerging technologies to make informed strategic decisions. Artificial intelligence, automation, cloud computing, and data analytics are reshaping every industry, and leaders who cannot engage meaningfully with these topics risk making costly strategic errors.\n\nThe pace of change in the digital age also demands a shift from long-range planning to adaptive strategy. Effective leaders now think in terms of strategic direction and iterative experimentation rather than rigid five-year plans. They create frameworks for rapid decision-making and empower their teams to act autonomously within clearly defined parameters.\n\nPerhaps most critically, digital-age leaders must champion a culture of innovation while maintaining operational discipline. This balance requires the ability to hold two seemingly contradictory objectives simultaneously: pursuing breakthrough innovations while ensuring consistent delivery of core business functions.\n\nEmotional intelligence remains the cornerstone of effective leadership in any era, but digital transformation amplifies its importance. At Matt Withers Consult, our Leadership Development programme prepares executives for these challenges through personalised coaching, strategic workshops, and ongoing mentorship designed for the demands of contemporary business leadership."
    ),
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ServiceViewModel = koinViewModel(),
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    val servicesState by viewModel.servicesState.collectAsState()

    HomeContent(
        servicesState = servicesState,
        modifier = modifier,
        onNavigateToServiceDetails = onNavigateToServiceDetails
    )
}

@Composable
private fun HomeContent(
    servicesState: DataUiState<List<ServiceModel>>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    Column(modifier = modifier) {
        TMWRSContentWrapper(
            dataState = servicesState,

            dataPopulated = {
                ServicesPopulated(
                    services = (servicesState as DataUiState.Populated).data,
                    onNavigateToServiceDetails = onNavigateToServiceDetails,
                )
            },

            dataEmpty = {
                TMWRSEmptyView(
                    primaryText = stringResource(R.string.services_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ServicesPopulated(
    services: List<ServiceModel>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf("All") }
    var expandedArticle by remember { mutableIntStateOf(-1) }
    val categories = listOf("All", "Strategy", "Operations", "HR")
    val filteredServices = if (selectedCategory == "All") services
    else services.filter { it.category == selectedCategory }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        item { HeroCarousel() }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = {
                            Text(
                                text = category,
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TMWRSPrimary,
                            selectedLabelColor = Color.White,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = TMWRSBorder,
                            selectedBorderColor = TMWRSPrimary,
                            enabled = true,
                            selected = selectedCategory == category,
                        ),
                    )
                }
            }
        }

        item { SectionHeader("OUR SERVICES") }

        items(filteredServices, key = { it.id }) { service ->
            ServiceCard(
                service = service,
                onClick = { onNavigateToServiceDetails(service.id) },
            )
        }

        item {
            Spacer(Modifier.height(8.dp))
            SectionHeader("INSIGHTS AND ARTICLES")
        }

        items(articles.size) { index ->
            ArticleCard(
                article = articles[index],
                onClick = { expandedArticle = index },
            )
        }

        item { Spacer(Modifier.height(16.dp)) }
    }

    if (expandedArticle >= 0) {
        val article = articles[expandedArticle]
        AlertDialog(
            onDismissRequest = { expandedArticle = -1 },
            title = {
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                )
            },
            text = {
                Text(
                    text = article.fullText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 22.sp,
                )
            },
            confirmButton = {
                TextButton(onClick = { expandedArticle = -1 }) {
                    Text("Close", color = TMWRSAccent)
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(8.dp),
        )
    }
}

@Composable
private fun HeroCarousel(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState(pageCount = { carouselItems.size })

    Column(modifier = modifier) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) { page ->
            val item = carouselItems[page]
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(item.imageRes),
                    contentDescription = item.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color(0xCC0A0A0A))
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xCCFFFFFF),
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(carouselItems.size) { index ->
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == pagerState.currentPage) TMWRSAccent else TMWRSBorder
                        )
                )
                if (index < carouselItems.size - 1) {
                    Spacer(Modifier.width(6.dp))
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium,
        color = TMWRSAccent,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 12.dp),
    )
}

@Composable
private fun ServiceCard(
    service: ServiceModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick)
            .border(1.dp, TMWRSBorder, RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(service.imageRes),
                contentDescription = service.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = service.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = service.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TMWRSMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "From £${service.price.toInt()}",
                    style = MaterialTheme.typography.labelLarge,
                    color = TMWRSAccent,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
private fun ArticleCard(
    article: Article,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick)
            .border(1.dp, TMWRSBorder, RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = article.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = article.excerpt,
                style = MaterialTheme.typography.bodySmall,
                color = TMWRSMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Read More",
                style = MaterialTheme.typography.labelLarge,
                color = TMWRSAccent,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
