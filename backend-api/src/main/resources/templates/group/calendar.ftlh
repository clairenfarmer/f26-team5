<#assign pageTitle="Calendar - HobbyCircles">
<#include "/shared/head.ftlh">
<#include "/shared/nav.ftlh">

    <!-- Calendar -->
    <div class="container my-4 mt-5" style="max-width: 75%;">
        <div class="card shadow-sm border-light">

            <!-- Header: month label with previous / next links -->
            <div class="card-header d-flex justify-content-between align-items-center bg-dark text-white p-2">
                <a href="/hobbygroups/calendar?month=${prevMonth}" class="btn btn-outline-light btn-sm py-0 px-2"
                    aria-label="Previous month">&lsaquo;</a>
                <div class="d-flex align-items-center gap-2">
                    <h3 class="mb-0 fs-6 fw-semibold">${monthLabel}</h3>
                    <#if !isCurrentMonth>
                        <a href="/hobbygroups/calendar" class="btn btn-outline-light btn-sm py-0 px-2">Today</a>
                    </#if>
                </div>
                <a href="/hobbygroups/calendar?month=${nextMonth}" class="btn btn-outline-light btn-sm py-0 px-2"
                    aria-label="Next month">&rsaquo;</a>
            </div>

            <div class="card-body p-0">
                <!-- Weekdays Header -->
                <div class="d-flex text-center fw-bold bg-light border-bottom py-1 text-muted small"
                    style="font-size: 0.75rem;">
                    <#list ["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"] as weekday>
                        <div style="width: 14.285%;">${weekday}</div>
                    </#list>
                </div>

                <!-- Calendar Grid -->
                <#list weeks as week>
                    <div class="d-flex<#if week?has_next> border-bottom</#if>" style="min-height: 85px;">
                        <#list week as day>
                            <div class="p-1 d-flex flex-column gap-1<#if day?has_next> border-end</#if><#if !day.inMonth> bg-light</#if>"
                                style="width: 14.285%;">

                                <#if day.today>
                                    <span class="badge rounded-pill bg-dark align-self-start">${day.dayOfMonth}</span>
                                <#else>
                                    <span class="small <#if day.inMonth && day.events?has_content>fw-semibold<#else>text-muted</#if>">${day.dayOfMonth}</span>
                                </#if>

                                <#list day.events as event>
                                    <a href="/hobbygroups/events/${event.id?c}"
                                        class="badge text-wrap text-start text-decoration-none p-1 <#if event.status?upper_case == "PUBLISHED">bg-warning text-dark<#else>bg-secondary</#if>"
                                        style="font-size: 0.65rem; line-height: 1.1;<#if !day.inMonth> opacity: 0.6;</#if>"
                                        title="${event.name}">
                                        ${event.timeLabel} &middot; ${event.name}
                                    </a>
                                </#list>
                            </div>
                        </#list>
                    </div>
                </#list>

            </div>
        </div>
    </div>

</body>

</html>