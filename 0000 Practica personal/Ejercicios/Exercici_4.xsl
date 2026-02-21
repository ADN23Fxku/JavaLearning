<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0"> 
  <!-- Plantilla raíz -->
  <xsl:template match="/restaurants">
  
    <html>
      <head>
        <style>
          body { font-family: Arial, Helvetica, sans-serif; margin:20px; 
          }
          h1 { font-size:20px; margin-bottom:12px; 
          }
          table { border-collapse: collapse; width: 100%; max-width:900px;
           }
          th, td { border: 1px solid #444; padding: 8px 10px; text-align: left; 
          }
          th { background:#f4f4f4;
           }
          .center { text-align:center; 
          }
          .small { font-size:0.9em; color:#555; 
          }
          
        </style>
      </head>
      
      <body>
        <h1>Restaurants d'estrella</h1>

        <table>

            <tr>
              <th>Nom</th>
              <th>Estil de cuina</th>
              <th>Nº  Estrelles</th>
              <th>Ciutat</th>
            </tr>

          
          <tbody>
            <xsl:for-each select="restaurant">
              <tr>
                <td><xsl:value-of select="nom"/></td>
                <td><xsl:value-of select="cuina"/></td>
                <td><xsl:value-of select="@estrelles_michelin"/></td>
                <td><xsl:value-of select="ciutat"/></td>
              </tr>
            </xsl:for-each>
          </tbody>
          
        </table>

        <p class="small">Kevin Chiquito Gonzalez</p>
        
      </body>
    </html>

 
  </xsl:template>
</xsl:stylesheet>
