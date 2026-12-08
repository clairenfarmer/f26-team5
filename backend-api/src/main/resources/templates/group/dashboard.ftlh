<#assign pageTitle="Dashboard - HobbyCircles">
<#include "/shared/head.ftlh">
<#include "/shared/nav.ftlh">

<!-- Main header -->
<section class="section" style="background: var(--dark-gray); color: white;">
                <div class="container">
                    <div class="grid grid-2" style="align-items: center;">
                        <div> <img class="card-img-top" src="/group/${group.id}/picture"
                                style="width: 306px; height: 204px;" /> </div>
                        <div>
                            <h1 style="font-size: 2.5rem; font-weight: 700; margin-bottom: 0.5rem; color: white;"
                                id="group-name">Welcome, ${group.name}!
                            </h1>
                            
                            <p style="font-size: 1.1rem; opacity: 0.9; margin-bottom: 1rem; color: white;"
                                id="group-bio">
                                Manage your events and view your group's details.</p>
                        </div>
                    </div>
                </div>
            </section>

<!-- Events -->
<section class="section">
    <div class="container">
        <h2>Your Events</h2>

        <#if events?has_content>
            <#list events as event>
                <div class="event-item">
                    <div class="event-header">
                        <div>
                            <div class="event-title">${event.name}</div>
                        </div>
                    </div>
                    <div class="event-details">
                        <div class="detail-item"><span class="detail-label">Time:</span> ${event.time!""}</div>
                        <div class="detail-item"><span class="detail-label">Location:</span> ${event.location!""}</div>
                        <div class="detail-item"><span class="detail-label">Status:</span> ${event.status!""}</div>
                        <div class="detail-item"><span class="detail-label">RSVPs:</span> ${event.rsvpCount}</div>
                    </div>
                    <div style="display: flex; gap: 1rem; margin-top: 1rem;">
                        <a href="/hobbygroups/events/${event.id?c}" class="btn btn-primary">View Details</a>
                        <form action="/hobbygroups/events/${event.id?c}/cancel" method="post"
                            onsubmit="return confirm('Are you sure you want to cancel this event? It will be permanently deleted along with its RSVPs.');">
                            <button type="submit" class="btn btn-outline"
                                style="color: var(--danger-color); border-color: var(--danger-color);">Cancel</button>
                        </form>
                    </div>
                </div>
            </#list>
        <#else>
            <p>You haven't created any events yet.</p>
        </#if>
    </div>
</section>

<!-- Comments and Questions -->
<div class="container">
    <div class="card mt-4">
        <div class="card-header">
            <h2 style="font-size: 1.3rem; font-weight: 700;">Questions and Comments</h2>
        </div>
        <div class="card-content">
            <#if comments?has_content>
                <#list comments as comment>
                    <div style="padding: 1.5rem; border-bottom: 1px solid var(--light-gray);">
                        <p style="font-weight: 600;">${comment.individualName!""}</p>
                        <p style="color: #666; line-height: 1.5;">${comment.message!""}</p>
                        <#if comment.replyMessage?? && comment.replyMessage?has_content>
                            <p style="font-weight: 600; margin-top: 1rem;">${comment.hobbyGroupName} (you)</p>
                            <p style="color: #666; line-height: 1.5;">${comment.replyMessage}</p>
                        <#else>
                            <form action="/hobbygroups/comments/${comment.id?c}/reply" method="post" style="margin-top: 1rem;">
                                <div style="display: flex; gap: 0.75rem; align-items: flex-start;">
                                    <textarea name="replyMessage" rows="2"
                                        placeholder="Write a reply..."
                                        maxlength="2000"
                                        required
                                        style="flex: 1; padding: 0.5rem 0.75rem; border: 1px solid var(--medium-gray); border-radius: var(--border-radius); font-size: 0.9rem; font-family: inherit; resize: vertical;"></textarea>
                                    <button type="submit" class="btn btn-primary" style="padding: 0.5rem 1rem; font-size: 0.9rem;">Reply</button>
                                </div>
                            </form>
                        </#if>
                    </div>
                </#list>
            <#else>
                <p class="p-4 mb-0">No questions or comments yet.</p>
            </#if>
        </div>
    </div>
</div>

<#if popup??>
<script>
    alert("${popup?js_string}");
</script>
</#if>

</body>

</html>
