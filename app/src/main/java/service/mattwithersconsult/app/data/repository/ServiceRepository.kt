package service.mattwithersconsult.app.data.repository

import service.mattwithersconsult.app.R
import service.mattwithersconsult.app.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Strategic Planning",
            description = "Comprehensive business strategy development including market analysis, competitive positioning, and long-term roadmap creation.",
            category = "Strategy",
            price = 500.0,
            imageRes = R.drawable.service_strategy,
        ),
        ServiceModel(
            id = 2,
            name = "Operational Efficiency",
            description = "Streamline your business processes, reduce waste, and maximize productivity across all departments.",
            category = "Operations",
            price = 450.0,
            imageRes = R.drawable.service_operations,
        ),
        ServiceModel(
            id = 3,
            name = "Organizational Restructuring",
            description = "Design optimal organizational structures that align with your strategic objectives and growth plans.",
            category = "Strategy",
            price = 600.0,
            imageRes = R.drawable.service_restructuring,
        ),
        ServiceModel(
            id = 4,
            name = "Change Management",
            description = "Guide your team through transitions with proven methodologies that minimize disruption and maximize adoption.",
            category = "HR",
            price = 400.0,
            imageRes = R.drawable.service_change,
        ),
        ServiceModel(
            id = 5,
            name = "Performance Optimization",
            description = "Data-driven analysis and improvement programs to enhance key performance indicators across your organization.",
            category = "Operations",
            price = 350.0,
            imageRes = R.drawable.service_performance,
        ),
        ServiceModel(
            id = 6,
            name = "Leadership Development",
            description = "Executive coaching and leadership programs designed to cultivate effective decision-making at every level.",
            category = "HR",
            price = 300.0,
            imageRes = R.drawable.service_leadership,
        ),
        ServiceModel(
            id = 7,
            name = "Market Entry Strategy",
            description = "Research-backed strategies for entering new markets, including risk assessment and opportunity analysis.",
            category = "Strategy",
            price = 550.0,
            imageRes = R.drawable.service_market,
        ),
        ServiceModel(
            id = 8,
            name = "Digital Transformation",
            description = "Navigate the complexities of digital adoption with tailored technology strategies and implementation support.",
            category = "Operations",
            price = 500.0,
            imageRes = R.drawable.service_digital,
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
