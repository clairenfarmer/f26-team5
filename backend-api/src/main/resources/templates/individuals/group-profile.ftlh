<#assign pageTitle="Group Profile - HobbyCircles">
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
                                id="group-name">${group.name}
                            </h1>
                            <p style="font-size: 1.2rem; opacity: 0.9; margin-bottom: 1rem; color: white;"
                                id="group-interest">
                                ${group.interest}</p>
                        </div>
                    </div>
                </div>
            </section>

            <!-- Main Content -->

            <section class="section">
                <div class="container">
                    <div class="grid grid-3" style="gap: 2rem;">

                        <!-- Column - Comments -->
                        <div style="grid-column: span 2;">

                            <h3 style="font-weight: 700;">Events</h2>
                                <#if events?has_content>
                                    <#list events as event>
                                        <div class="event-item">
                                            <div class="event-header">
                                                <div>
                                                    <div class="event-title">${event.name}</div>
                                                </div>
                                            </div>
                                            <div class="event-details">
                                                <div class="detail-item"><span class="detail-label">Date and Time:</span>
                                                    ${event.time!""}</div>
                                                <div class="detail-item"><span class="detail-label">Location:</span>
                                                    ${event.location!""}</div>
                                                
                                            </div>
                                            <div style="display: flex; gap: 1rem; margin-top: 1rem;">
                                                <form action="/individuals/event/${event.id}" method="get">
                                                <a href="/individuals/event/${event.id?c}" class="btn btn-primary">View
                                                    Details</a>
                                                </form>
                                            </div>
                                        </div>
                                    </#list>
                                    <#else>
                                        <p>This group has not created any events yet.</p>
                                </#if>

                        </div>

                    </div>
                </div>
            </section>


            <section class="section">
                <div class="container">
                    <div class="grid grid-3" style="gap: 2rem;">

                        <!-- Column - Comments -->
                        <div style="grid-column: span 2;">

                            <!-- Comments and Questions -->
                            <div class="card">
                                <div class="card-header">
                                    <h2 style="font-size: 1.3rem; font-weight: 700;">Questions and Comments</h2>
                                </div>

                                <div class="card-content">
                                    <div style="padding: 1.5rem; border-bottom: 1px solid var(--light-gray);">
                                        <form action="/individuals/groups/${groupId}/comment" method="post">
                                            <div class="mb-3">
                                                <label for="message" class="form-label">Leave a question or comment:
                                                </label>
                                                <textarea name="message" rows="2"
                                        placeholder="Write a message..."
                                        maxlength="2000"
                                        required
                                        style="flex: 1; padding: 0.5rem 0.75rem; border: 1px solid var(--medium-gray); border-radius: var(--border-radius); font-size: 0.9rem; font-family: inherit; resize: vertical;"></textarea>
                                            </div>
                                            <button type="submit" class="btn btn-dark">Submit</button>
                                        </form>
                                    </div>

                                    <#if comments?has_content>
                                        <#list comments as comment>
                                            <div style="padding: 1.5rem; border-bottom: 1px solid var(--light-gray);">
                                                <p style="font-weight: 600;">${comment.individualName!""}</p>
                                                <p style="color: #666; line-height: 1.5;">${comment.message!""}</p>
                                                <#if comment.replyMessage?? && comment.replyMessage?has_content>
                                                    <p style="font-weight: 600; margin-top: 1rem;">
                                                        ${comment.hobbyGroupName} (you)</p>
                                                    <p style="color: #666; line-height: 1.5;">${comment.replyMessage}
                                                    </p>
                                                </#if>
                                            </div>
                                        </#list>
                                        <#else>
                                            <p class="p-4 mb-0">No questions or comments yet.</p>
                                    </#if>
                                </div>
                            </div>
                        </div>

                        <!-- Right Column - Times & Events -->
                        <div>

                            <!-- About -->
                            <div class="card" style="margin-bottom: 2rem;">
                                <div class="card-header">
                                    <h2 style="font-size: 1.3rem; font-weight: 700;">About</h2>
                                </div>
                                <div class="card-content">
                                    <p id="group -bio" style="line-height: 1.6; color: #666;">
                                        ${group.bio}
                                    </p>
                                </div>
                            </div>



                        </div>

                    </div>
                </div>
            </section>



            </body>




            </html>