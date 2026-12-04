<#assign pageTitle="Browse Groups - HobbyCircles">
    <#include "/shared/head.ftlh">
        <#include "/shared/nav.ftlh">

    <section class="section">
      <div class="container">
        <div
          style="background: white; padding: 1.5rem; border-radius: var(--border-radius); box-shadow: var(--box-shadow); margin-bottom: 2rem;">
          <h3 style="font-weight: 700; margin-bottom: 1rem;">Filter Groups</h3>
          <form action="/individuals/browse" method="get">
          <div class="grid grid-4" style="gap: 1rem;">
            <div>
              <label style="margin-bottom: 0.5rem;">Interest Tags</label>
              <select style="width: 100%;" name="interest">
                <option value="">Any Interests</option>
                <option value="CRAFTS" <#if selectedInterest=='CRAFTS'>selected</#if>>Crafts</option>
                <option value="MUSIC" <#if selectedInterest=='MUSIC'>selected</#if>>Music</option>
                <option value="SPORTS" <#if selectedInterest=='SPORTS'>selected</#if>>Sports</option>
                <option value="GAMES" <#if selectedInterest=='GAMES'>selected</#if>>Games</option>
                <option value="OUTDOORS" <#if selectedInterest=='OUTDOORS'>selected</#if>>Outdoors</option>
                <option value="TECHNOLOGY" <#if selectedInterest=='TECHNOLOGY'>selected</#if>>Technology</option>
                <option value="EDUCATION" <#if selectedInterest=='EDUCATION'>selected</#if>>Education</option>
                <option value="FOOD" <#if selectedInterest=='FOOD'>selected</#if>>Food</option>
                <option value="FILM" <#if selectedInterest=='FILM'>selected</#if>>Film</option>
                <option value="OTHER" <#if selectedInterest=='OTHER'>selected</#if>>Other</option>
              </select>
            </div>
            
            <div style="display: flex; align-items: flex-end;">
              <button class="btn btn-primary" style="width: 100%;" type="submit">Apply Filters</button>
            </div>
            <#if selectedInterest?has_content>
                    <a href="/individuals/browse" class="clear">Clear</a>
            </#if>
          </div>
          </form>
        </div>
      </div>
    </section>

    <!-- Groups Grid -->
    <section class="section">
      <div class="container">
        <div class="row row-cols-1 row-cols-md-3 g-4">
        <#list groups as group>
          <div class="group-card">
            <div class="group-image">
              <img class="card-img-top" src="/group/${group.id}/picture" height="220px" />
            </div>
            <div class="group-info">
              <h3 class="group-name">${group.name}</h3>
              <p class="trainer-interest">${group.interest}</p>
              <div class="group-bio">${group.bio}</div>
              <!-- CHANGE REF FOR BUTTONS -->
              <button class="btn btn-outline"><a style="text-decoration: none; color: gray;"
                  href="groupPage.html">View Group</a>
              </button>
              <button class="btn btn-outline" onclick="alert('Group Joined!')" style="width: 100%;">Join
                Group</button>
            </div>
          </div>
          <#else>
                    <p class="empty">No groups found.</p>
          </#list>

          

        </div>
      </div>
    </section>

    


</body>


</html>