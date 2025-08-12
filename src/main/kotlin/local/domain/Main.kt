package local.domain

import org.jooq.Meta
import org.jooq.SQLDialect
import org.jooq.impl.DSL
import java.sql.DriverManager

class Main : Runnable {

    override fun run() {
        val connection = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "")
        val ctx = DSL.using(connection, SQLDialect.H2)
        val init = """
<information_schema>
    <schemata>
        <schema>
            <schema_name>DEFAULT</schema_name>
            <comment></comment>
        </schema>
    </schemata>
    <tables>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <table_type>BASE TABLE</table_type>
            <comment></comment>
        </table>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <table_type>VIEW</table_type>
            <comment></comment>
        </table>
    </tables>
    <views>
        <view>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <view_definition>CREATE VIEW "VW_T1" AS SELECT
                "DEFAULT"."T1"."ID",
                "DEFAULT"."T1"."STR"
                FROM "DEFAULT"."T1"
            </view_definition>
        </view>
    </views>
    <columns>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>ID</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>ID</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
    </columns>
</information_schema>
        """.trimIndent()

        val target = """
<information_schema>
    <schemata>
        <schema>
            <schema_name>DEFAULT</schema_name>
            <comment></comment>
        </schema>
    </schemata>
    <tables>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <table_type>BASE TABLE</table_type>
            <comment></comment>
        </table>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <table_type>VIEW</table_type>
            <comment></comment>
        </table>
    </tables>
    <views>
        <view>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <view_definition>CREATE VIEW "VW_T1" AS SELECT
                "DEFAULT"."T1"."ID",
                "DEFAULT"."T1"."STR"
                FROM "DEFAULT"."T1"
            </view_definition>
        </view>
    </views>
    <columns>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>ID_NEW</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>ID</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
    </columns>
</information_schema>
        """.trimIndent()



        val initial = ctx.meta(init)
        val tgt = ctx.meta(target)
        ctx.meta().default().migrateTo(initial).executeBatch()
        val queries = ctx.meta().default().migrateTo(tgt).executeBatch()
    }

    private fun Meta.default() = filterSchemas { it.name == "DEFAULT" }
}

fun main() {
    Main().run()
}
