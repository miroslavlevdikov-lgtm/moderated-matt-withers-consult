package service.mattwithersconsult.app.ui.composable.screen.servicedetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import service.mattwithersconsult.app.R
import service.mattwithersconsult.app.data.model.ServiceModel
import service.mattwithersconsult.app.ui.composable.shared.TMWRSContentWrapper
import service.mattwithersconsult.app.ui.composable.shared.TMWRSEmptyView
import service.mattwithersconsult.app.ui.state.DataUiState
import service.mattwithersconsult.app.ui.theme.TMWRSAccent
import service.mattwithersconsult.app.ui.theme.TMWRSMuted
import service.mattwithersconsult.app.ui.theme.TMWRSPrimary
import service.mattwithersconsult.app.ui.viewmodel.ServiceDetailsViewModel
import org.koin.androidx.compose.koinViewModel

private val extendedDescriptions = mapOf(
    1 to "Our Strategic Planning service provides a comprehensive framework for business growth and competitive advantage. We work closely with your leadership team to understand your current market position, identify growth opportunities, and develop actionable strategies that deliver measurable results.\n\nOur approach combines rigorous market analysis with deep industry expertise to create strategies that are both ambitious and achievable. We consider market dynamics, competitive pressures, regulatory environments, and internal capabilities to build a roadmap that guides your organisation toward its long-term objectives.\n\nEvery strategic plan we develop includes clear milestones, key performance indicators, and accountability frameworks to ensure successful execution.",
    2 to "Our Operational Efficiency service identifies and eliminates waste across your business processes, enabling you to do more with less while maintaining quality and customer satisfaction.\n\nWe conduct thorough assessments of your current workflows, supply chain operations, and resource allocation to pinpoint inefficiencies and bottlenecks. Our team then designs streamlined processes that reduce costs, improve throughput, and enhance overall operational performance.\n\nUsing lean methodologies and continuous improvement frameworks, we help your organisation build a culture of operational excellence that sustains long-term efficiency gains.",
    3 to "Our Organisational Restructuring service helps you design and implement structures that align with your strategic goals and enable effective decision-making at every level.\n\nWe assess your current organisational design, reporting relationships, and decision-making processes to identify structural impediments to performance. Our recommendations are based on best practices in organisational design, tailored to your specific industry, culture, and strategic objectives.\n\nWe guide you through the entire restructuring process, from initial design through implementation and change management, ensuring minimal disruption and maximum buy-in.",
    4 to "Our Change Management service ensures that organisational transitions are executed smoothly, with broad stakeholder engagement and minimal disruption to ongoing operations.\n\nWe use proven change management methodologies to build awareness, create desire for change, develop knowledge, foster ability, and reinforce new behaviours across your organisation. Our approach prioritises clear communication, stakeholder engagement, and practical support to ensure lasting adoption.\n\nFrom technology implementations to mergers and cultural transformations, we provide the structured support your team needs to navigate change successfully.",
    5 to "Our Performance Optimisation service uses data-driven analysis to identify improvement opportunities and implement targeted programmes that enhance your organisation's key performance indicators.\n\nWe establish baseline measurements, set ambitious but achievable targets, and design intervention programmes that address the root causes of underperformance. Our approach combines quantitative analysis with qualitative insights to create comprehensive improvement strategies.\n\nWe work alongside your team to implement changes, monitor progress, and adjust approaches based on real-time performance data.",
    6 to "Our Leadership Development service cultivates effective leaders at every level of your organisation through personalised coaching, immersive workshops, and structured development programmes.\n\nWe assess your current leadership capabilities, identify gaps, and design development pathways that build the specific competencies your organisation needs. Our programmes cover strategic thinking, emotional intelligence, decision-making, communication, and team leadership.\n\nEach programme is tailored to your organisation's culture, challenges, and strategic direction, ensuring that leadership development directly supports business objectives.",
    7 to "Our Market Entry Strategy service provides research-backed guidance for organisations seeking to expand into new markets, whether geographic, demographic, or industry-based.\n\nWe conduct comprehensive market research, competitive analysis, and risk assessments to help you understand the opportunity landscape and develop an entry approach that maximises your chances of success. Our strategies address pricing, distribution, positioning, partnership opportunities, and regulatory requirements.\n\nWe support you through every stage of market entry, from initial research and planning through launch and early-stage optimisation.",
    8 to "Our Digital Transformation service helps organisations navigate the complexities of technology adoption with clear strategies that align digital initiatives with business objectives.\n\nWe assess your current digital maturity, identify high-impact transformation opportunities, and develop phased implementation roadmaps that manage risk while delivering rapid value. Our approach considers technology, process, people, and culture dimensions to ensure comprehensive transformation.\n\nFrom cloud migration and automation to data analytics and customer experience platforms, we provide the strategic guidance and implementation support needed to succeed in the digital economy.",
)

private val serviceFeatures = mapOf(
    1 to listOf("Market Analysis and Research", "Competitive Positioning Strategy", "Growth Roadmap Development", "Stakeholder Alignment Workshops", "Risk Assessment and Mitigation"),
    2 to listOf("Process Mapping and Analysis", "Lean Methodology Implementation", "Cost Reduction Strategies", "Workflow Automation Planning", "Performance Metrics Design"),
    3 to listOf("Organisational Design Review", "Reporting Structure Optimisation", "Role and Responsibility Alignment", "Transition Planning", "Cultural Integration Support"),
    4 to listOf("Stakeholder Impact Assessment", "Communication Strategy Development", "Training Programme Design", "Adoption Monitoring", "Resistance Management"),
    5 to listOf("KPI Framework Development", "Data Analysis and Benchmarking", "Improvement Programme Design", "Progress Tracking Systems", "Continuous Improvement Culture"),
    6 to listOf("Leadership Competency Assessment", "Executive Coaching Sessions", "Workshop Facilitation", "360-Degree Feedback Programmes", "Succession Planning Support"),
    7 to listOf("Market Opportunity Analysis", "Competitive Landscape Mapping", "Entry Model Evaluation", "Risk and Compliance Assessment", "Go-to-Market Strategy"),
    8 to listOf("Digital Maturity Assessment", "Technology Roadmap Creation", "Change Readiness Evaluation", "Implementation Support", "Digital Skills Development"),
)

@Composable
fun ServiceDetailsScreen(
    serviceId: Int,
    modifier: Modifier = Modifier,
    viewModel: ServiceDetailsViewModel = koinViewModel(),
    onNavigateToCheckout: (serviceId: Int) -> Unit,
) {
    val serviceState by viewModel.serviceState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.observeServiceById(serviceId)
    }

    ServiceDetailsContent(
        serviceState = serviceState,
        modifier = modifier,
        onNavigateToCheckout = onNavigateToCheckout
    )
}

@Composable
private fun ServiceDetailsContent(
    serviceState: DataUiState<ServiceModel>,
    modifier: Modifier = Modifier,
    onNavigateToCheckout: (serviceId: Int) -> Unit,
) {
    Column(modifier = modifier) {
        TMWRSContentWrapper<ServiceModel>(
            dataState = serviceState,

            dataPopulated = {
                ServicesDetailsPopulated(
                    service = (serviceState as DataUiState.Populated).data,
                    onNavigateToCheckout = onNavigateToCheckout,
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
private fun ServicesDetailsPopulated(
    service: ServiceModel,
    modifier: Modifier = Modifier,
    onNavigateToCheckout: (serviceId: Int) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(service.imageRes),
            contentDescription = service.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp)),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = service.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 22.sp,
            )

            Spacer(Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, TMWRSAccent),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Text(
                    text = service.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = TMWRSAccent,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "From £${service.price.toInt()}",
                style = MaterialTheme.typography.titleLarge,
                color = TMWRSAccent,
                fontWeight = FontWeight.SemiBold,
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = extendedDescriptions[service.id] ?: service.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 24.sp,
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "KEY FEATURES",
                style = MaterialTheme.typography.labelMedium,
                color = TMWRSAccent,
            )

            Spacer(Modifier.height(12.dp))

            val features = serviceFeatures[service.id] ?: emptyList()
            features.forEach { feature ->
                Row(
                    modifier = Modifier.padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = TMWRSAccent,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { onNavigateToCheckout(service.id) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TMWRSPrimary)
            ) {
                Text(
                    text = stringResource(R.string.button_book_consultation_text),
                    fontWeight = FontWeight.SemiBold,
                )
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}
