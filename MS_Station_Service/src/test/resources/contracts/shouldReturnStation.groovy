
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "Should return station details by ID"

    request {
        method GET()
        urlPath('/stations/1')
    }

    response {
        status OK()

        headers {
            contentType(applicationJson())
        }

        body(
            id: 1,
            name: "EV Station A",
            location: "Vijayawada",
            totalSlots: 10,
            availableSlots: 7,
            status: "Available"
        )
    }
}
