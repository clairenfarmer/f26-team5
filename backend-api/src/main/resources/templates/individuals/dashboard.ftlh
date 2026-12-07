<#assign pageTitle="Individual Dashboard - HobbyCircles">
    <#include "/shared/head.ftlh">
        <#include "/shared/nav.ftlh">

            <!-- Main header -->
            <section class="section">
                <div class="container">
                    <div class="dashboard-header">
                        <div class="dashboard-title">Welcome, ${individual.name()}!</div>
                        <div class="dashbaord-subtitle">Manage your active groups and RSVP'd events</div>
                    </div>
                </div>

                <!-- Stats -->
                <div class="container">
                    <div class="row row-cols-1 row-cols-md-3 g-4">
                        <div class="col">
                            <div class="card text-center h-100">
                                <div class="card-body">
                                    <h1 class="card-title">${rsvps?size}</h1>
                                    <p class="card-text">Upcoming Events</p>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card text-center h-100">
                                <div class="card-body">
                                    <h1 class="card-title">${individual.interests()?size}</h1>
                                    <p class="card-text">Interests Tagged</p>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card text-center h-100">
                                <div class="card-body">
                                    <h1 class="card-title">${comments?size}</h1>
                                    <p class="card-text">Comments Written</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Upcoming events -->
            <section class="section pb-5">
                <div class="container">
                    <h2>Upcoming Events</h2>

                   <#list rsvps as rsvp>

                    <div class="event-item">
                        <div class="event-header">
                            <div>
                                <div class="event-title">${rsvp.eventName()}</div>
                                <span class="event-status event-upcoming">RSVP'd</span>
                            </div>
                        </div>
                        <div class="event-details">
                            <div class="detail-item"><span class="detail-label">Date & Time:</span> ${rsvp.eventTime()}
                            </div>
                            <div class="detail-item"><span class="detail-label">Location:</span> ${rsvp.eventLocation()} </div>
                        </div>
                        <div style="display: flex; gap: 1rem; margin-top: 1rem;">
                            <button class="btn btn-primary" onclick="window.location.href='events.html'">View
                                Details</button>
                            <button class="btn btn-outline" onclick="alert('Event cancelled')"
                                style="color: var(--danger-color); border-color: var(--danger-color);">Cancel</button>
                        </div>
                    </div>
                    <#else>
                        <p>You haven't RSVP'd to any events yet.</p>
                    </#list>

                </div>
            </section>



    </body>

</html>