# JPQL and Pagination Implementation Guide

## Overview
This guide documents the comprehensive JPQL (Java Persistence Query Language) and pagination implementation added to your DineDesk Backend project.

## What's Been Added

### 1. Enhanced Repositories with JPQL Queries

#### CustomerRepository
- **Basic Queries**: Find by name, contact, preferences
- **Search Queries**: Keyword search across all fields
- **Filtering**: Customers with/without preferences, contact info
- **Ordering**: Sort by name, contact availability

#### AdminRepository
- **Authentication**: Find by email
- **Permission Management**: Search by permissions, multiple permissions
- **Domain Filtering**: Find by email domain
- **Advanced Search**: Keyword search across name, email, permissions

#### UserRepository
- **Role Management**: Find by role, multiple roles
- **Contact Management**: Users with/without phone numbers
- **Domain Filtering**: Find by email domain
- **Advanced Search**: Multi-criteria search with optional parameters

#### RestaurantRepository
- **Location-based**: Find by location, location patterns
- **Content Search**: Search by name, description, or both
- **Media Filtering**: Restaurants with/without images
- **Advanced Search**: Multi-criteria search with optional parameters

#### ReservationRepository
- **Time-based**: Find by date range, specific dates, today's reservations
- **User/Table Relations**: Find by user ID, table ID
- **Guest Management**: Find by guest count ranges
- **Statistics**: Get reservation statistics for date ranges
- **JOIN FETCH**: Optimized queries with user and table details

#### TableEntityRepository
- **Availability**: Find available/unavailable tables
- **Capacity Management**: Find by exact capacity, capacity ranges
- **Reservation Relations**: Tables with/without reservations, min reservations
- **Statistics**: Get table statistics (count, capacity, availability)
- **Advanced Search**: Multi-criteria search with optional parameters

### 2. Enhanced Services with Pagination Support

All services now include:
- **Paginated Methods**: All repository methods wrapped with pagination
- **Business Logic**: Enhanced update methods with proper error handling
- **Advanced Queries**: Service methods for complex JPQL queries
- **Statistics**: Methods for getting aggregated data

### 3. Enhanced Controllers with RESTful Endpoints

Each controller now provides:
- **Basic CRUD**: Create, Read, Update, Delete operations
- **Paginated Endpoints**: `/paginated` endpoints with sorting
- **Search Endpoints**: Multiple search and filter options
- **Advanced Search**: Multi-criteria search endpoints
- **Statistics Endpoints**: Data aggregation endpoints

## API Endpoints Reference

### Customer Endpoints
```
GET /api/customers/paginated?page=0&size=10&sortBy=name&sortDir=asc
GET /api/customers/search/name?name=John&page=0&size=10
GET /api/customers/contact/{contact}
GET /api/customers/search/contact?pattern=%555%&page=0&size=10
GET /api/customers/with-preferences?page=0&size=10
GET /api/customers/search/preference?preference=vegetarian&page=0&size=10
GET /api/customers/exact-preference/{preference}
GET /api/customers/search/keyword?keyword=john&page=0&size=10
GET /api/customers/ordered/name?page=0&size=10
GET /api/customers/with-contact?page=0&size=10
```

### Admin Endpoints
```
GET /api/admins/paginated?page=0&size=10&sortBy=name&sortDir=asc
GET /api/admins/email/{email}
GET /api/admins/search/name?name=admin&page=0&size=10
GET /api/admins/search/permission?permission=user&page=0&size=10
GET /api/admins/exact-permission/{permission}
GET /api/admins/with-permissions?page=0&size=10
GET /api/admins/ordered/name?page=0&size=10
GET /api/admins/search/keyword?keyword=admin&page=0&size=10
GET /api/admins/email-domain/{domain}?page=0&size=10
GET /api/admins/multiple-permissions?permission1=user&permission2=table&page=0&size=10
```

### User Endpoints
```
GET /api/users/paginated?page=0&size=10&sortBy=name&sortDir=asc
GET /api/users/email/{email}
GET /api/users/role/{role}?page=0&size=10
GET /api/users/search?keyword=john&page=0&size=10
GET /api/users/role/{role}/search?name=john&page=0&size=10
GET /api/users/with-phone?page=0&size=10
GET /api/users/complex-search?role=USER&keyword=john&page=0&size=10
GET /api/users/email-domain/{domain}?page=0&size=10
GET /api/users/without-phone?page=0&size=10
GET /api/users/role/{role}/with-phone?page=0&size=10
GET /api/users/ordered/name?page=0&size=10
GET /api/users/ordered/role-name?page=0&size=10
GET /api/users/search/phone?pattern=%555%&page=0&size=10
GET /api/users/roles?roles=USER,ADMIN&page=0&size=10
GET /api/users/advanced-search?role=USER&keyword=john&hasPhone=true&page=0&size=10
```

### Restaurant Endpoints
```
GET /api/restaurants/paginated?page=0&size=10&sortBy=name&sortDir=asc
GET /api/restaurants/location/{location}?page=0&size=10
GET /api/restaurants/search?keyword=pizza&page=0&size=10
GET /api/restaurants/location/{location}/search?name=pizza&page=0&size=10
GET /api/restaurants/complex-search?location=NYC&keyword=pizza&page=0&size=10
GET /api/restaurants/with-images?page=0&size=10
GET /api/restaurants/search/description?keyword=italian&page=0&size=10
GET /api/restaurants/ordered/name?page=0&size=10
GET /api/restaurants/ordered/location-name?page=0&size=10
GET /api/restaurants/search/location-pattern?locationPattern=%NY%&page=0&size=10
GET /api/restaurants/search/name-or-description?keyword=pizza&page=0&size=10
GET /api/restaurants/advanced-search?location=NYC&keyword=pizza&hasImage=true&page=0&size=10
```

### Table Endpoints
```
GET /api/tables/paginated?page=0&size=10&sortBy=tableNumber&sortDir=asc
GET /api/tables/available?page=0&size=10
GET /api/tables/capacity?minCapacity=2&maxCapacity=6&page=0&size=10
GET /api/tables/available/capacity?minCapacity=4&page=0&size=10
GET /api/tables/search?pattern=T%&page=0&size=10
GET /api/tables/popular?page=0&size=10
GET /api/tables/complex-search?available=true&minCapacity=2&maxReservations=5&page=0&size=10
GET /api/tables/exact-capacity/{capacity}?page=0&size=10
GET /api/tables/unavailable?page=0&size=10
GET /api/tables/ordered/capacity?page=0&size=10
GET /api/tables/ordered/table-number?page=0&size=10
GET /api/tables/capacity-range?minCapacity=2&maxCapacity=6&available=true&page=0&size=10
GET /api/tables/no-reservations?page=0&size=10
GET /api/tables/min-reservations/{minReservations}?page=0&size=10
GET /api/tables/statistics
GET /api/tables/advanced-search?available=true&minCapacity=2&maxCapacity=6&tableNumberPattern=T%&maxReservations=5&page=0&size=10
GET /api/tables/search/pattern-ordered?pattern=T%&page=0&size=10
```

### Reservation Endpoints
```
GET /api/reservations/paginated?page=0&size=10&sortBy=reservationTime&sortDir=desc
GET /api/reservations/user/{userId}?page=0&size=10
GET /api/reservations/table/{tableId}?page=0&size=10
GET /api/reservations/date-range?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59&page=0&size=10
GET /api/reservations/guest-count?minGuests=2&maxGuests=6&page=0&size=10
GET /api/reservations/user/{userId}/upcoming?page=0&size=10
GET /api/reservations/with-details?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59
GET /api/reservations/complex-search?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59&userName=john&tableNumber=T1&page=0&size=10
GET /api/reservations/user/{userId}/past?page=0&size=10
GET /api/reservations/exact-guest-count/{guestCount}?page=0&size=10
GET /api/reservations/today?page=0&size=10
GET /api/reservations/date/{date}?page=0&size=10
GET /api/reservations/ordered/time?page=0&size=10
GET /api/reservations/ordered/guest-count?page=0&size=10
GET /api/reservations/with-user-details?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59
GET /api/reservations/with-table-details?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59
GET /api/reservations/statistics?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59
GET /api/reservations/advanced-search?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59&userId=1&tableId=1&minGuests=2&maxGuests=6&page=0&size=10
```

## Pagination Parameters

All paginated endpoints support these parameters:
- `page`: Page number (0-based, default: 0)
- `size`: Number of items per page (default: 10)
- `sortBy`: Field to sort by (varies by entity)
- `sortDir`: Sort direction - "asc" or "desc" (default: "asc")

## JPQL Query Types Implemented

### 1. Basic JPQL Queries
- Simple WHERE clauses
- LIKE patterns with CONCAT
- NULL checks
- ORDER BY clauses

### 2. Advanced JPQL Queries
- JOIN FETCH for eager loading
- GROUP BY with aggregation
- HAVING clauses
- Complex WHERE conditions

### 3. Native SQL Queries
- Complex multi-table joins
- Database-specific functions
- Performance-optimized queries
- Statistical aggregations

## Testing the Implementation

### 1. Basic Pagination Test
```bash
# Test basic pagination
curl "http://localhost:8080/api/customers/paginated?page=0&size=5&sortBy=name&sortDir=asc"
```

### 2. Search Functionality Test
```bash
# Test search by name
curl "http://localhost:8080/api/customers/search/name?name=John&page=0&size=10"

# Test keyword search
curl "http://localhost:8080/api/customers/search/keyword?keyword=john&page=0&size=10"
```

### 3. Advanced Search Test
```bash
# Test advanced user search
curl "http://localhost:8080/api/users/advanced-search?role=USER&keyword=john&hasPhone=true&page=0&size=10"

# Test advanced table search
curl "http://localhost:8080/api/tables/advanced-search?available=true&minCapacity=2&maxCapacity=6&page=0&size=10"
```

### 4. Statistics Test
```bash
# Test table statistics
curl "http://localhost:8080/api/tables/statistics"

# Test reservation statistics
curl "http://localhost:8080/api/reservations/statistics?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59"
```

## Performance Considerations

### 1. Pagination Benefits
- Reduced memory usage
- Faster response times
- Better user experience
- Scalable data handling

### 2. JPQL Optimization
- JOIN FETCH for eager loading
- Indexed field queries
- Optimized WHERE clauses
- Native queries for complex operations

### 3. Best Practices
- Use appropriate page sizes (10-50 items)
- Index frequently queried fields
- Use native queries for complex statistics
- Implement caching for frequently accessed data

## Error Handling

All endpoints include proper error handling:
- 404 for not found resources
- 400 for bad requests
- 500 for server errors
- Proper HTTP status codes

## Future Enhancements

Consider adding:
- Caching layer (Redis)
- Full-text search (Elasticsearch)
- Query result caching
- Performance monitoring
- API rate limiting

## Conclusion

Your DineDesk Backend now has comprehensive JPQL and pagination support across all entities. This implementation provides:

- **Flexible Querying**: Multiple ways to search and filter data
- **Performance**: Pagination reduces memory usage and improves response times
- **Scalability**: Can handle large datasets efficiently
- **Maintainability**: Clean, well-documented code structure
- **Extensibility**: Easy to add new queries and endpoints

The implementation follows Spring Boot best practices and provides a solid foundation for your restaurant management system.